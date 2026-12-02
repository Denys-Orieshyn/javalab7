import workshop.task_1_1.AbbrivationBuilder;
import workshop.task_1_2.Factorial;
import workshop.task_2_1.Developer;
import workshop.task_2_1.DeveloperService;
import workshop.task_2_2.Company;
import workshop.task_2_2.Customer;
import workshop.task_2_2.LineItem;
import workshop.task_2_2.Order;
import workshop.task_3_1.BestPriceFinder;
import workshop.task_3_1.ProductPrice;
import workshop.task_3_1.Shop;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.stream.Collectors;

// Демонстрація всіх завдань Lambda workshop у консолі
public class Main {

    public static void main(String[] args) {
        System.out.println("===== Task 1.1: абревіатура =====");
        List<String> words = Arrays.asList("Name", null, "Petronomics", "", "Surname");
        System.out.println(words + " -> " + AbbrivationBuilder.build(words));

        System.out.println("\n===== Task 1.2: факторіал без рекурсії =====");
        for (long n : new long[]{0, 1, 5, 10, 20}) {
            System.out.printf("%2d! = %d (rangeClosed) = %d (iterate)%n",
                    n, Factorial.factorial(n), Factorial.factorialIterate(n));
        }

        System.out.println("\n===== Task 2.1: мови команди =====");
        Developer polyglot = new Developer("esoteric");
        polyglot.add("clojure");
        polyglot.add("scala");
        polyglot.add("go");
        Developer busy = new Developer("pragmatic");
        busy.add("java");
        busy.add("go");
        System.out.println(DeveloperService.getLanguages(List.of(polyglot, busy)));

        System.out.println("\n===== Task 2.2: компанія, замовлення, постачальники =====");
        Company company = demoCompany();
        System.out.println("Усі замовлення: " + company.getOrders());
        company.getCustomers().forEach(customer -> System.out.printf(
                "%-5s (%s): сума замовлень %.2f, найдорожчий товар %.2f%n",
                customer.getName(), customer.getCity(),
                customer.getTotalOrderValue(), customer.getMostExpensiveItemValue()));
        Map<String, Double> byCity = company.getCustomers().stream()
                .collect(Collectors.groupingBy(Customer::getCity,
                        Collectors.summingDouble(Customer::getTotalOrderValue)));
        System.out.println("Сума замовлень за містами: " + byCity);

        System.out.println("\n===== Task 3.1: пошук цін (кожен магазин відповідає 1 с) =====");
        List<Shop> shops = Arrays.asList(new Shop("BestPrice"), new Shop("LetsSaveBig"),
                new Shop("MyFavoriteShop"), new Shop("BuyItAll"), new Shop("ShopEasy"));
        measure("Sequential", shops, BestPriceFinder::findPricesSequential);
        measure("Parallel", shops, BestPriceFinder::findPricesParallel);
        measure("Future", shops, BestPriceFinder::findPricesFuture);
        measure("Future async", shops, BestPriceFinder::findPricesFutureAsync);
        measure("Future (common pool)", shops, BestPriceFinder::findPricesFutureCommonPool);
    }

    private static void measure(String title, List<Shop> shops,
                                BiFunction<List<Shop>, String, List<ProductPrice>> finder) {
        long start = System.nanoTime();
        List<ProductPrice> prices = finder.apply(shops, "myPhone27S");
        long millis = (System.nanoTime() - start) / 1_000_000;
        System.out.printf("%-22s %5d ms, магазинів: %d%n", title, millis, prices.size());
    }

    // Ті самі дані, що й у тестах (CompanyDomain)
    private static Company demoCompany() {
        Order.resetNextOrderNumber();
        Company company = new Company("Bloggs Shed Supplies");

        Order fredOrder = new Order();
        fredOrder.addLineItem(new LineItem("shed", 50.0));
        fredOrder.addLineItems("cup", 1.5, 3);
        fredOrder.addLineItems("saucer", 1.0, 3);
        fredOrder.addLineItem(new LineItem("chair", 12.50));
        fredOrder.addLineItem(new LineItem("table", 1.0));
        Customer fred = new Customer("Fred", "London");
        fred.addOrder(fredOrder);
        company.addCustomer(fred);

        Order maryOrder = new Order();
        maryOrder.addLineItem(new LineItem("cat", 150.0));
        maryOrder.addLineItem(new LineItem("big shed", 500.0));
        maryOrder.addLineItems("cup", 1.5, 4);
        maryOrder.addLineItems("saucer", 1.5, 4);
        maryOrder.addLineItem(new LineItem("sofa", 120.0));
        maryOrder.addLineItem(new LineItem("dog", 75.0));
        Customer mary = new Customer("Mary", "Liphook");
        mary.addOrder(maryOrder);
        company.addCustomer(mary);

        Order billOrder1 = new Order();
        billOrder1.addLineItem(new LineItem("shed", 50.0));
        billOrder1.addLineItems("gnome", 7.50, 43);
        Order billOrder2 = new Order();
        billOrder2.addLineItem(new LineItem("bowl", 1.25));
        billOrder2.addLineItem(new LineItem("goldfish", 0.50));
        Order billOrder3 = new Order();
        billOrder3.addLineItem(new LineItem("table", 1.0));
        Customer bill = new Customer("Bill", "London");
        bill.addOrder(billOrder1);
        bill.addOrder(billOrder2);
        bill.addOrder(billOrder3);
        company.addCustomer(bill);

        return company;
    }
}
