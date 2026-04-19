import java.util.*;

public class ShoppingSystem {
    public static void main(String[] args) {

        List<String> products = new ArrayList<>();
        Set<String> categories = new HashSet<>();
        Map<String, Double> priceMap = new HashMap<>();

        // Add data
        products.add("Laptop");
        products.add("Mobile");
        products.add("Shoes");

        categories.add("Electronics");
        categories.add("Fashion");
        categories.add("Electronics"); // duplicate ignored

        priceMap.put("Laptop", 70000.0);
        priceMap.put("Mobile", 20000.0);
        priceMap.put("Shoes", 3000.0);

        // Sort products
        Collections.sort(products);

        // Search
        System.out.println("Search Mobile: " + products.contains("Mobile"));

        // Remove product
        products.remove("Shoes");
        priceMap.remove("Shoes");

        // Display
        System.out.println("Products: " + products);
        System.out.println("Categories: " + categories);
        System.out.println("Prices: " + priceMap);
    }
}