package murach.data;

import java.nio.file.Path;
import java.util.ArrayList;

import murach.model.Product;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class ProductIOTest {

    private static final String PRODUCTS_PATH =
            Path.of("src", "main", "webapp", "WEB-INF", "products.txt").toString();

    @Test
    void getProductsLoadsAllFourProducts() {
        ArrayList<Product> products = ProductIO.getProducts(PRODUCTS_PATH);

        assertEquals(4, products.size());
        assertEquals("8601", products.get(0).getCode());
        assertEquals("$14.95", products.get(0).getPriceCurrencyFormat());
        assertEquals("pf01", products.get(1).getCode());
        assertEquals("$12.95", products.get(1).getPriceCurrencyFormat());
    }

    @Test
    void getProductFindsExistingAndReturnsNullForUnknown() {
        Product product = ProductIO.getProduct("jr01", PRODUCTS_PATH);
        assertNotNull(product);
        assertEquals("Joe Rut - Genuine Wood Grained Finish", product.getDescription());
        assertEquals(14.95, product.getPrice(), 0.001);

        assertNull(ProductIO.getProduct("unknown", PRODUCTS_PATH));
    }
}
