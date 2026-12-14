
import java.util.Objects;

public class Product {
    private final String sku;
    private final String name;
    private final String category;
    private final long priceKopecks;
    private final int quantity;

    public Product(String sku, String name, String category,
                   long priceKopecks, int quantity) {

        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("Артикул не может быть пустым");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException("Категория не может быть пустой");
        }
        if (priceKopecks <= 0) {
            throw new IllegalArgumentException("Цена должна быть больше 0");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Количество не может быть отрицательным");
        }

        this.sku = sku;
        this.name = name;
        this.category = category;
        this.priceKopecks = priceKopecks;
        this.quantity = quantity;
    }

    public String getSku() {
        return sku;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public long getPriceKopecks() {
        return priceKopecks;
    }

    public int getQuantity() {
        return quantity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product product)) return false;

        return sku.equals(product.sku);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sku);
    }

    @Override
    public String toString() {
        return "product {" +
                "sku='" + sku + '\'' +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", priceKopecks=" + priceKopecks +
                ", quantity=" + quantity +
                '}';
    }
}
