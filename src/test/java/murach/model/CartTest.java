package murach.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CartTest {

    @Test
    void addUpdateAndRemoveItemsWorkProperly() {
        Cart cart = new Cart();
        Product cd1 = new Product("8601", "86 (the band) - True Life Songs and Pictures", 14.95);
        Product cd2 = new Product("pf01", "Paddlefoot - The First CD", 12.95);

        cart.addItem(new LineItem(cd1, 1));
        cart.addItem(new LineItem(cd2, 2));
        assertEquals(2, cart.getCount());
        assertEquals("$25.90", cart.getItems().get(1).getTotalCurrencyFormat());

        cart.addItem(new LineItem(cd1, 3));
        assertEquals(2, cart.getCount());
        assertEquals(3, cart.getItems().get(0).getQuantity());
        assertEquals("$44.85", cart.getItems().get(0).getTotalCurrencyFormat());

        cart.removeItem(new LineItem(cd1, 0));
        assertEquals(1, cart.getCount());
        assertEquals("pf01", cart.getItems().get(0).getProduct().getCode());

        cart.removeItem("pf01");
        assertEquals(0, cart.getCount());
    }
}
