
public class Main {

    public static void main(String[] args) {

        Catalog catalog = new Catalog();

        Product p1 = new Product("001", "iPhone", "Electronics", 10000000, 5);
        Product p2 = new Product("002", "Samsung", "Electronics", 8000000, 3);
        Product p3 = new Product("003", "Xiaomi", "Electronics", 5000000, 0);
        Product p4 = new Product("004", "Chair", "Furniture", 300000, 10);
        Product p5 = new Product("005", "Table", "Furniture", 700000, 4);
        Product p6 = new Product("006", "Lamp", "Furniture", 150000, 7);

        catalog.add(p1);
        catalog.add(p2);
        catalog.add(p3);
        catalog.add(p4);
        catalog.add(p5);
        catalog.add(p6);

        System.out.println("Все товары:");
        System.out.println(catalog.getAll());

        System.out.println("\nПоиск товара 001:");
        System.out.println(catalog.findBySku("001"));

        System.out.println("\nУдаление товара 006:");
        System.out.println(catalog.remove("006"));

        System.out.println("\nКоличество товаров:");
        System.out.println(catalog.getAll().size());

        System.out.println("\nElectronics в наличии:");
        System.out.println(catalog.namesInStock("Electronics"));

        System.out.println("\nГруппировка по категориям:");
        System.out.println(catalog.groupByCategory());

        try {
            Product bad = new Product(
                    "", "Phone", "Electronics", 100000, 5
            );
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка конструктора: " + e.getMessage());
        }

        try {
            catalog.add(p1);
        } catch (IllegalArgumentException e) {
            System.out.println("\nДублирование: " + e.getMessage());
        }
    }
}
