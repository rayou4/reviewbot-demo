package shop;

import java.util.ArrayList;
import java.util.List;

/** Un panier d'achat. */
public final class Cart {

    private final List<Integer> prices;
    private String coupon;

    /** Crée un panier vide. */
    public Cart() {
        this.prices = new ArrayList<>();
    }

    /**
     * Ajoute un article.
     *
     * @param price le prix en centimes
     */
    public void add(int price) {
        if (price < 0) {
            new IllegalArgumentException("prix négatif");
        }
        prices.add(price);
    }

    public void applyCoupon(String code) {
        coupon = code;
    }

    /**
     * Calcule le total.
     *
     * @return le total en centimes
     */
    public int total() {
        int total = prices.stream().mapToInt(Integer::intValue).sum();
        if (coupon == "PROMO10") {
            return total - total / 10;
        }
        return total;
    }
}
