package workshop.task_3_1;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Created by olenasyrota on 6/28/16.
 * This is from chapter 11 of a book "Java 8 in Action: Lambdas, Streams and functional-style programming"
 *
 * Task 3.1: порівняння часу пошуку цін (кожен магазин "думає" 1 секунду):
 * послідовний потік, паралельний потік, CompletableFuture зі своїм пулом потоків.
 */
public class BestPriceFinder {

    private static final Function<ProductPrice, ProductPrice> FINALPRICER = price -> {
        price.calculateFinalPrice();
        return price;
    };

    // Пул з потоків-демонів: вони не заважають програмі завершитись.
    // Анонімний клас ThreadFactory з оригіналу замінено лямбдою (ThreadFactory — функціональний інтерфейс).
    private static Executor daemonPool(int size) {
        return Executors.newFixedThreadPool(size, runnable -> {
            Thread thread = new Thread(runnable);
            thread.setDaemon(true);
            return thread;
        });
    }

    private static Function<Shop, ProductPrice> shopPricer(String product) {
        return shop -> new ProductPrice(shop.getName(), shop.getPrice(product), 0.08, 0.05);
    }

    // 1. Послідовний потік: магазини опитуються по черзі (≈ 1 с × кількість магазинів)
    public static List<ProductPrice> findPricesSequential(List<Shop> shops, String product) {
        return shops.stream()
                .map(shopPricer(product).andThen(FINALPRICER))
                .collect(Collectors.toList());
    }

    // 2. Паралельний потік: робота ділиться між потоками спільного ForkJoinPool
    public static List<ProductPrice> findPricesParallel(List<Shop> shops, String product) {
        return shops.parallelStream()
                .map(shopPricer(product).andThen(FINALPRICER))
                .collect(Collectors.toList());
    }

    // 3. CompletableFuture зі своїм пулом: по одному потоку на магазин
    public static List<ProductPrice> findPricesFuture(List<Shop> shops, String product) {
        Executor executor = daemonPool(shops.size());

        List<CompletableFuture<ProductPrice>> priceFutures = shops.stream()
                .map(shop -> CompletableFuture
                        .supplyAsync(() -> shopPricer(product).apply(shop), executor)
                        .thenApply(FINALPRICER))
                .collect(Collectors.toList());

        // окремий потік: спочатку запускаємо всі задачі, потім чекаємо результати (join)
        return priceFutures.stream()
                .map(CompletableFuture::join)
                .collect(Collectors.toList());
    }

    // 4. Те саме, але фінальна ціна рахується асинхронно в окремому пулі (thenApplyAsync)
    public static List<ProductPrice> findPricesFutureAsync(List<Shop> shops, String product) {
        Executor executorPrice = daemonPool(shops.size());
        Executor executorFinalPrice = daemonPool(shops.size());

        List<CompletableFuture<ProductPrice>> priceFutures = shops.stream()
                .map(shop -> CompletableFuture
                        .supplyAsync(() -> shopPricer(product).apply(shop), executorPrice)
                        .thenApplyAsync(FINALPRICER, executorFinalPrice))
                .collect(Collectors.toList());

        return priceFutures.stream()
                .map(CompletableFuture::join)
                .collect(Collectors.toList());
    }

    // 5. Дослідження: CompletableFuture без свого пулу — використовується спільний ForkJoinPool,
    // у якому потоків приблизно стільки, скільки ядер процесора
    public static List<ProductPrice> findPricesFutureCommonPool(List<Shop> shops, String product) {
        List<CompletableFuture<ProductPrice>> priceFutures = shops.stream()
                .map(shop -> CompletableFuture
                        .supplyAsync(() -> shopPricer(product).apply(shop))
                        .thenApply(FINALPRICER))
                .collect(Collectors.toList());

        return priceFutures.stream()
                .map(CompletableFuture::join)
                .collect(Collectors.toList());
    }
}
