package onlineshop;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Cart - Сагсны класс
 * Product-той Aggregation харьцаатай
 * (Product нь Cart-аас гадна бие даан оршино)
 */
public class Cart implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<Product> items;  // Aggregation: Product жагсаалт

    /**
     * Байгуулагч функц (Constructor)
     */
    public Cart() {
        this.items = new ArrayList<>();
    }

    /**
     * Бараа нэмэх
     */
    public void addItem(Product p) {
        items.add(p);
    }

    /**
     * Бараа хасах
     * @param p Хасах бараа
     */
    public void removeItem(Product p) {
        items.remove(p);
    }

    /**
     * Нийт үнийг бодох
     * @return Нийт дүн
     */
    public double calculateTotal() {
        double total = 0;
        for (Product p : items) {
            total += p.getPrice();
        }
        return total;
    }

    /**
     * Сагс цэвэрлэх
     */
    public void clear() {
        items.clear();
    }

    /**
     * Сагс хоосон эсэх
     */
    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<Product> getItems() {
        return new ArrayList<>(items);
    }

    public int getItemCount() {
        return items.size();
    }

    /**
     * Дахин тодорхойлох функц (Override)
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Сагс (");
        sb.append(items.size()).append(" бараа):\n");
        for (Product p : items) {
            sb.append("  - ").append(p.toString()).append("\n");
        }
        sb.append("Нийт: ").append(String.format("%.0f", calculateTotal())).append("₮");
        return sb.toString();
    }
}
