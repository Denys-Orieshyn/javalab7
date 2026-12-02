package workshop.task_3_1;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class BestPriceFinderTest {

    private final List<Shop> shops = Arrays.asList(new Shop("BestPrice"),
            new Shop("LetsSaveBig"),
            new Shop("MyFavoriteShop"),
            new Shop("BuyItAll"),
            new Shop("ShopEasy"));

    // Запускає спосіб пошуку, друкує час і результати; перевіряє, що ціна є від кожного магазину
    private void measure(String title, BiFunction<List<Shop>, String, List<ProductPrice>> finder) {
        long start = System.nanoTime();
        List<ProductPrice> res = finder.apply(shops, "myPhone27S");
        long duration = (System.nanoTime() - start) / 1_000_000;
        System.out.println(title + " done in " + duration + " msecs");
        res.forEach(System.out::println);

        assertEquals(shops.size(), res.size());
        assertEquals(shops.stream().map(Shop::getName).collect(Collectors.toList()),
                res.stream().map(ProductPrice::getShopName).collect(Collectors.toList()));
    }

    @Test
    public void findPricesSequential() {
        measure("Sequential", BestPriceFinder::findPricesSequential);
    }

    @Test
    public void findPricesParallel() {
        measure("Parallel", BestPriceFinder::findPricesParallel);
    }

    @Test
    public void findPricesFuture() {
        measure("Future", BestPriceFinder::findPricesFuture);
    }

    @Test
    public void findPricesFutureAsync() {
        measure("Future async", BestPriceFinder::findPricesFutureAsync);
    }

    @Test
    public void findPricesFutureCommonPool() {
        measure("Future (common pool)", BestPriceFinder::findPricesFutureCommonPool);
    }
}
