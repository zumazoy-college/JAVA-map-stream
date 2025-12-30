import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Order> orders = Arrays.asList(
                new Order(1, "Маргарита", 2600, LocalDate.now(), "in progress"),
                new Order(2, "София", 4501, LocalDate.of(2000, 10, 1), "completed"),
                new Order(3, "Артем", 3214, LocalDate.of(2010, 5, 20), "completed"),
                new Order(4, "Максим", 225, LocalDate.of(2011, 3, 30), "completed"),
                new Order(5, "Маргарита", 800, LocalDate.of(2020, 12, 13), "in progress"),
                new Order(6, "Василиса", 500, LocalDate.of(2020, 2, 4), "completed"),
                new Order(7, "Маргарита", 501, LocalDate.of(2023, 11, 3), "completed"),
                new Order(8, "Оптимус прайм", 200000.99, LocalDate.of(1, 1, 1), "completed"),
                new Order(9, "Оптимус прайм", 999, LocalDate.of(2023, 1, 1), "completed"),
                new Order(10, "Ростислав", 321, LocalDate.of(2023, 1, 2), "in progress"),
                new Order(11, "Артем", 420, LocalDate.of(2024, 4, 27), "completed"),
                new Order(12, "Владимир", 499, LocalDate.of(2024, 5, 6), "completed"),
                new Order(13, "Владимир", 100, LocalDate.of(2024, 10, 4), "in progress")
        );

        System.out.println("\n1. Все завершенные заказы с суммой больше 500, отфильтрованные по дате:");
        sort_filter(orders);

        System.out.println("\n2. Общее количество заказов и общая сумма для каждого клиента:");
        map(orders);

        System.out.println("\n3. Клиент с наибольшим количеством заказов:");
        search(orders);

        System.out.println("\n4. Клиенты с суммарными заказами более 1000 руб:");
        filter(orders);
    }

    private static void sort_filter(List<Order> _orders){
        List<Order> newOrders = _orders.stream().filter(order -> "completed".equalsIgnoreCase(order.getStatus())).
                filter(order -> order.getAmount() > 500).sorted(Comparator.comparing(Order::getOrderDate)).toList();

        System.out.println("=".repeat(65));
        System.out.printf("%-4s | %-15s | %-10s | %-11s | %-15s%n", "ID", "Имя клиента", "Сумма", "Дата заказа", "Статус");
        System.out.println("-".repeat(65));
        for (Order order: newOrders){
            System.out.printf("%-4d | %-15s | %-10.2f | %-11s | %-15s%n", order.getOrderId(), order.getCustomerName(), order.getAmount(), order.getOrderDate(), order.getStatus());
        }
    }

    private static void map(List<Order> _orders){
        Map<String, Long> customerOrders = _orders.stream().collect(Collectors.groupingBy(Order::getCustomerName, Collectors.counting()));
        Map<String, Double> customerAmount = _orders.stream().collect(Collectors.groupingBy(Order::getCustomerName, Collectors.summingDouble(Order::getAmount)));

        System.out.println("=".repeat(35));
        System.out.printf("%-15s | %-15s%n", "Имя клиента", "Кол-во заказов");
        System.out.println("-".repeat(35));
        customerOrders.forEach((name, count) ->
                System.out.printf("%-15s | %-15d%n", name, count));

        System.out.println("=".repeat(35));
        System.out.printf("%-15s | %-15s%n", "Имя клиента", "Сумма заказов");
        System.out.println("-".repeat(35));
        customerAmount.forEach((name, totalAmount) ->
                System.out.printf("%-15s | %-15.2f%n", name, totalAmount));
    }

    private static void search(List<Order> _orders){
        Map<String, Long> customerOrders = _orders.stream().collect(Collectors.groupingBy(Order::getCustomerName, Collectors.counting()));

        Map.Entry<String, Long> customerMostOrders = customerOrders.entrySet().stream().max(Map.Entry.comparingByValue()).orElseThrow(() -> new RuntimeException("Список заказов пуст."));

        System.out.printf("%s: %d заказа/ов%n", customerMostOrders.getKey(), customerMostOrders.getValue());
    }

    private static void filter(List<Order> _orders){
        Map<String, Double> customerAmount = _orders.stream().collect(Collectors.groupingBy(Order::getCustomerName, Collectors.summingDouble(Order::getAmount)));

        List<Map.Entry<String, Double>> customerFilter = customerAmount.entrySet().stream().filter(entry -> entry.getValue() > 1000).sorted(Map.Entry.comparingByKey()).toList();

        System.out.println("=".repeat(35));
        System.out.printf("%-15s | %-15s%n", "Имя клиента", "Сумма заказов");
        System.out.println("-".repeat(35));
        for (var entry : customerFilter) {
            System.out.printf("%-15s | %-15.2f%n", entry.getKey(), entry.getValue());
        }
    }
}