package org.example;

import java.util.Random;
import java.util.function.Supplier;

public class SupplierTest {
    public static void main(String[] args) {
        Supplier<Product> getter = () -> {
            String[] names = {"product1", "product2", "product3"};
            double[] prices = {2.55, 999.99, 1000.55, 500.00};
            String[] categories = {"electronics", "food", "clothing"};
            String[] grades = {"A", "B", "C"};

            Random rand = new Random();
            String name = names[rand.nextInt(names.length)];
            double price = prices[rand.nextInt(prices.length)];
            String category = categories[rand.nextInt(categories.length)];
            String grade = grades[rand.nextInt(grades.length)];

            return new Product(name, price, category, grade);
        };

        System.out.println(getter.get());
    }
}
