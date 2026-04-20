import java.util.Objects;

public class Product {
    int id;
    String name;
    int price;
    String category;

    public Product(int id, String name, int price, String category) {
        this.id = id;
        this.price = price;
        this.name = name;
        this.category = category;
    }
    @Override

    public String toString() {
        return ("Товар[артикул=" + id + " ,название=" + name + " ,цена=" + price + " ,категория=" + category + "]");
    }

    public boolean equals(Object o) {
        if (this == o) {return true;}
        if (o == null || getClass() != o.getClass()){ return false;}
        Product other = (Product) o;
        return id == other.id && Objects.equals(category, other.category);
    }




}
