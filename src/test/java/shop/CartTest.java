package shop;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CartTest {

    @Test
    void addsPrices() {
        Cart cart = new Cart();
        cart.add(250);
        cart.add(100);
        assertEquals(350, cart.total());
    }

    @Test
    void refusesNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> new Cart().add(-1));
    }
}
