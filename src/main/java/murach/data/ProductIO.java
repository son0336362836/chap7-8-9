package murach.data;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

import murach.model.Product;

public class ProductIO {

    public static Product getProduct(String code, String filepath) {
        if (code == null || code.isBlank() || filepath == null) {
            return null;
        }
        File file = new File(filepath);
        if (!file.exists()) {
            return null;
        }
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = in.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 3) {
                    String productCode = parts[0].trim();
                    if (productCode.equalsIgnoreCase(code.trim())) {
                        String description = parts[1].trim();
                        double price = Double.parseDouble(parts[2].trim());
                        return new Product(productCode, description, price);
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println(e);
        }
        return null;
    }

    public static ArrayList<Product> getProducts(String filepath) {
        ArrayList<Product> products = new ArrayList<>();
        if (filepath == null) {
            return products;
        }
        File file = new File(filepath);
        if (!file.exists()) {
            return products;
        }
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = in.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 3) {
                    String code = parts[0].trim();
                    String description = parts[1].trim();
                    double price = Double.parseDouble(parts[2].trim());
                    products.add(new Product(code, description, price));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println(e);
        }
        return products;
    }
}
