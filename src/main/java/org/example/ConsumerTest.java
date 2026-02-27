package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.util.function.Consumer;

public class ConsumerTest {

    public static void main(String[] args) {
        Product product = new Product("product1", 2.55, "food", "A");
        String printParameter = "console";

        Consumer<Product> printer = p -> {
            if ("file".equalsIgnoreCase(printParameter)) {
                try (FileWriter fw = new FileWriter("product.txt", true)) {
                    fw.write(p.toString() + System.lineSeparator());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println(p);
            }
        };
        printer.accept(product);
    }
}
