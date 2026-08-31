import com.shop.*;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.math.BigDecimal;
import java.util.Scanner;

public class Main {

    static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        ProductRepository productRepository = context.getBean(ProductRepository.class);
        productRepository.create(new Product("apple", BigDecimal.valueOf(10)));
        productRepository.create(new Product("banana", BigDecimal.valueOf(15)));
        productRepository.create(new Product("grape", BigDecimal.valueOf(20)));

        CartService cartService = context.getBean(CartService.class);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("1 - Show products");
            System.out.println("2 - Add product to cart");
            System.out.println("3 - Remove product from cart");
            System.out.println("4 - Show cart");
            System.out.println("0 - Exit");

            System.out.print("Choose: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1 -> {
                    productRepository.findAll()
                            .forEach(product -> System.out.println(product.id + " " + product.name));
                }

                case 2 -> {
                    System.out.print("Enter product id: ");
                    Long id = scanner.nextLong();
                    try {
                        cartService.add(id);
                        System.out.println("Product added to cart");
                    } catch (ProductNotFoundException e) {
                        System.out.println(e.getMessage());
                    }
                }

                case 3 -> {
                    System.out.print("Enter product id: ");
                    Long id = scanner.nextLong();
                    try {
                        cartService.delete(id);
                        System.out.println("Product deleted from cart");
                    } catch (ProductNotFoundInCartException e) {
                        System.out.println(e.getMessage());
                    }
                }

                case 4 -> {
                    System.out.println("Cart:");
                    cartService.getProducts()
                            .forEach(product -> System.out.println(product.name));
                }

                case 0 -> {
                    context.close();
                    return;
                }

                default -> System.out.println("Unknown command");
            }
        }
    }
}
