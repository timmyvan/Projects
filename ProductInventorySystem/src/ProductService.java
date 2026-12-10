import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ProductService {
    private final List<Product> products = new ArrayList<>();

    public void initialProducts() {

        products.add(new Product(101, "Laptop", "Electronics", 1200, 5));
        products.add(new Product(102, "Mouse", "Electronics", 25, 50));
        products.add(new Product(103, "Keyboard", "Electronics", 75, 20));
        products.add(new Product(104, "Rice", "Food", 30, 100));
        products.add(new Product(105, "Coffee", "Food", 15, 0));
        products.add(new Product(106, "Chair", "Furniture", 150, 10));
        products.add(new Product(107, "Table", "Furniture", 250, 4));
        products.add(new Product(108, "Monitor", "Electronics", 300, 8));
        products.add(new Product(109, "Tea", "Food", 10, 40));
        products.add(new Product(110, "Desk", "Furniture", 200, 0));
    }

    //1.
    public void addProduct(Product product){
        products.add(product);
    }

    //2.
    public List<Product> getAllProducts(){
        return new ArrayList<>(products);
    }

    //2.
    public void displayAllProducts(){
        for (Product product : products){
            product.displayProduct();
        }
    }

    //3.
    public Product searchProduct(int id){
        for(Product product : products){
            if(product.getId() == id){
                return product;
            }
        }

        return null;
    }

    //4.
    public boolean updateProduct(Product p){
        Product oldProduct = searchProduct(p.getId());

        if(oldProduct != null){
            oldProduct.setName(p.getName());
            oldProduct.setCategory(p.getCategory());
            oldProduct.setPrice(p.getPrice());
            oldProduct.setQuantity(p.getQuantity());

            return true;
        }
        return false;
    }

    //5.
    public void deleteProduct(int id){
        products.removeIf(p -> p.getId() == id);
    }

    //6.
    public void filterByCategory(String category){
        products.stream().filter(p -> p.getCategory().equalsIgnoreCase(category))
                .forEach(Product::displayProduct);
    }

    //7,
    public void sortByPrice(){
        products.stream().sorted((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()))
                .forEach(Product::displayProduct);
    }

    //8.
    public void findMostExpensive(){
        Product result = products.stream().max((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()))
                .orElse(null);
        if(result != null){
            result.displayProduct();
        }
    }

    //9.
    public void findCheapest(){
        Product result = products.stream().min((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()))
                .orElse(null);
        if(result != null){
            result.displayProduct();
        }
    }

    //10.
    public double totalInventoryValue(){
        return products.stream().mapToDouble(Product::getTotalValue).sum();
    }

    //11.
    public double averagePrice(){
        return products.stream().mapToDouble(Product::getPrice).average().orElse(0);
    }

    //12
    public void groupByCategory(){
        Map<String, List<Product>> grouped =
                products.stream()
                        .collect(java.util.stream.Collectors.groupingBy(Product::getCategory));

        grouped.forEach((category, list) -> {
            System.out.println("Category: " + category);
            list.forEach(Product::displayProduct);
        });

    }

    //13
    public void outOfStock(){
        products.stream().filter(p -> p.getQuantity() == 0).forEach(Product::displayProduct);
    }

    //14
    public void lowStock(){
        products.stream().filter(p -> p.getQuantity() <= 5).forEach(Product::displayProduct);
    }

    //15
    public void displayStatistics() {

        System.out.println("Total Products: " + products.size());

        System.out.println("Total Quantity: " +
                products.stream().mapToInt(Product::getQuantity).sum());

        System.out.println("Total Inventory Value: " + totalInventoryValue());

        System.out.println("Average Price: " + averagePrice());

        System.out.println("--- Category Counts ---");

        for (String category : new String[]{"Electronics", "Food", "Furniture"}) {
            long count = products.stream()
                    .filter(p -> p.getCategory().equals(category))
                    .count();

            System.out.println(category + ": " + count);
        }
    }
    public int getProductCount() {
        return products.size();
    }
}

