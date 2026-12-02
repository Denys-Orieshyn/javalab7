package workshop.task_2_2;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.summingDouble;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class Exercise2OrdersTest extends CompanyDomain
{
    /**
     *  Aggregate the total order values by city.
     */
    @Test
    public void totalOrderValuesByCity()
    {
        // групуємо клієнтів за містом і сумуємо вартість їхніх замовлень
        Map<String, Double> map = this.company.getCustomers().stream()
                .collect(groupingBy(Customer::getCity, summingDouble(Customer::getTotalOrderValue)));

        assertEquals(2, map.size());
        assertEquals(446.25, map.get("London"), 0.0);
        assertEquals(857.0, map.get("Liphook"), 0.0);
    }

    /**
     * Extra credit. Create a map where the values are customers and the key is the price of
     * the most expensive item that the customer ordered.
     */
    @Test
    public void mostExpensiveItem()
    {
        // ключ — ціна найдорожчого товару клієнта, значення — список клієнтів з такою ціною
        Map<Double, List<Customer>> map = this.company.getCustomers().stream()
                .collect(groupingBy(Customer::getMostExpensiveItemValue));

        assertEquals(2, map.size());
        assertEquals(2, map.entrySet().size());
        assertEquals(
                Arrays.asList(
                        this.company.getCustomerNamed("Fred"),
                        this.company.getCustomerNamed("Bill")),
                map.get(50.0));
    }

    // Додатково: getOrders (відрефакторений на лямбди) повертає замовлення всіх клієнтів
    @Test
    public void allOrders()
    {
        assertEquals(5, this.company.getOrders().size());
        assertEquals(null, this.company.getCustomerNamed("Nobody"));
    }
}
