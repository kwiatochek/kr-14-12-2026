import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Catalog {

    private final Map<String, Product> products = new HashMap<>();

    public void add(Product x) {
        if (x == null) {
            throw new IllegalArgumentException("Товар не может быть null");
        }

        if (products.containsKey(x.getSku())) {
            throw new IllegalArgumentException("Товар с таким артикулом уже существует");
        }

        products.put(x.getSku(), x);
    }

    public Product findBySku(String sku) {
        return products.get(sku);
    }
    public boolean remove(String sku) {
        return products.remove(sku) != null;
    }

    public List<Product> getAll() {
        return List.copyOf(products.values());
    }

    public List<String> namesInStock(String category) {
        return products.values().stream()
                .filter(p -> p.getCategory().equals(category))
                .filter(p -> p.getQuantity() > 0)
                .sorted(Comparator.comparingLong(Product::getPriceKopecks))
                .map(Product::getName)
                .collect(Collectors.toList());
    }

    public Map<String, List<Product>> groupByCategory() {
        return products.values().stream()
                .collect(Collectors.groupingBy(Product::getCategory));
    }
}
