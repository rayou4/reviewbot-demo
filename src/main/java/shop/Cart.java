package shop;

import java.util.ArrayList;
import java.util.List;

/** Un panier d'achat. */
public final class Cart {

    private final List<Integer> prices;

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
            throw new IllegalArgumentException("prix négatif");
        }
        prices.add(price);
    }

    /**
     * Calcule le total.
     *
     * @return le total en centimes
     */
    public int total() {
        return prices.stream().mapToInt(Integer::intValue).sum();
    }
}
