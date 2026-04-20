import java.util.Arrays;
import java.util.Objects;

public class Order {
    String customer;
    Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    @Override
    public String toString() {
        return ("Заказ покупателя " + customer + " , товар " + Arrays.toString(basket));
    }

    public boolean equals(Object i) {
        if (this == i) {
            return true;
        }
        if (i == null || getClass() != i.getClass()) {
            return false;
        }
        Order other = (Order) i;
        if (this.basket.length != other.basket.length) return false;
        if (Objects.equals(this.customer, other.customer)) {
            return false;
        }
        for (int j = 0; j < basket.length; j++) {
            if (Objects.equals(this.basket[j], other.basket[j])) {
                return false;
            }

        }


        return true;


    }

}


