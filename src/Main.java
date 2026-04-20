import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello SkyPro!");
        //taks 1
        System.out.println("Task1");

        Product product = new Product(1, "Лук", 80, "Овощи");
        Product product1 = new Product(2, "Зубная паста", 100, "Уход");

        System.out.println(product);
        System.out.println(product1);

        //task2
        System.out.println("Task2");

        Product a1 = new Product(1, "Бананы", 230, "Еда");
        Product a2 = new Product(1, "Сардины", 444, "Еда");
        Product a3 = new Product(2, "Фонарик", 920, "Разное");

        System.out.println("Сравнение a1 и a2 " + a1.equals(a2));
        System.out.println("Сравнение a1 и а2 "+ a1.equals(a3));

        //task3
        System.out.println("Task3");

        Product p1 = new Product(23, "Телевизор", 12300, "техника");
        Product p2 = new Product(55, "Вода", 600, "газировка");


        Product[] basket1 = {p1};
        Product[] basket2 = {p2};

        Order order = new Order("Покукатель1", basket1);
        Order order1 = new Order("Покупатель1", basket2);



        System.out.println(Arrays.toString(basket1));
        System.out.println(Arrays.toString(basket2));

        System.out.println("Заказы одинаковые? " + order.equals(order1));


    }
}