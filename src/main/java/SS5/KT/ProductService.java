package SS5.KT;

import java.util.*;

public class ProductService {

    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product p) throws InvalidProductException {

        boolean exists = products.stream()
                .anyMatch(product -> product.getId() == p.getId());

        if (exists) {
            throw new InvalidProductException("ID already exists!");
        }

        products.add(p);
    }

    public void displayProducts() {

        System.out.printf("%-5s %-15s %-10s %-10s %-10s\n",
                "ID", "Name", "Price", "Qty", "Category");

        for (Product p : products) {
            System.out.printf("%-5d %-15s %-10.2f %-10d %-10s\n",
                    p.getId(),
                    p.getName(),
                    p.getPrice(),
                    p.getQuantity(),
                    p.getCategory());
        }
    }

    public void updateQuantity(int id, int newQty) throws InvalidProductException {

        Optional<Product> optionalProduct = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();

        if (optionalProduct.isPresent()) {
            optionalProduct.get().setQuantity(newQty);
        } else {
            throw new InvalidProductException("Product not found!");
        }
    }

    public void deleteOutOfStock() {

        products.removeIf(p -> p.getQuantity() == 0);

    }
}
