package onlineshop;

/**
 * Clothing - Хувцасны класс
 * Product классаас удамшина (Inheritance)
 */
public class Clothing extends Product {
    private static final long serialVersionUID = 1L;

    private String size;
    private String color;

    /**
     * Байгуулагч функц (Constructor)
     */
    public Clothing(int productId, String name, double price, int stockQuantity,
                    String size, String color) {
        super(productId, name, price, stockQuantity);
        this.size = size;
        this.color = color;
    }

    /**
     * Мэдээлэл харуулах - Override
     */
    @Override
    public String getDetails() {
        return String.format(
            "Бараа: %s\nХэмжээ: %s\nӨнгө: %s\nҮнэ: %.0f₮\nҮлдэгдэл: %d ширхэг",
            name, size, color, price, stockQuantity
        );
    }

    // Getter, Setter
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    /**
     * Дахин тодорхойлох функц (Override)
     */
    @Override
    public String toString() {
        return "[Хувцас] " + name + " (" + size + ") - " + String.format("%.0f", price) + "₮";
    }
}
