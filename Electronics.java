package onlineshop;

/**
 * Electronics - Цахилгаан барааны класс
 * Product классаас удамшина (Inheritance)
 */
public class Electronics extends Product {
    private static final long serialVersionUID = 1L;

    private int warrantyPeriod;  // Баталгаат хугацаа (сараар)
    private String brand;

    /**
     * Байгуулагч функц (Constructor)
     */
    public Electronics(int productId, String name, double price, int stockQuantity,
                       int warrantyPeriod, String brand) {
        super(productId, name, price, stockQuantity);
        this.warrantyPeriod = warrantyPeriod;
        this.brand = brand;
    }

    /**
     * Мэдээлэл харуулах - Override
     */
    @Override
    public String getDetails() {
        return String.format(
            "Бараа: %s\nБрэнд: %s\nҮнэ: %.0f₮\nБаталгаат хугацаа: %d сар\nҮлдэгдэл: %d ширхэг",
            name, brand, price, warrantyPeriod, stockQuantity
        );
    }

    // Getter, Setter
    public int getWarrantyPeriod() { return warrantyPeriod; }
    public void setWarrantyPeriod(int warrantyPeriod) { this.warrantyPeriod = warrantyPeriod; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    /**
     * Дахин тодорхойлох функц (Override)
     */
    @Override
    public String toString() {
        return "[Цахилгаан] " + brand + " " + name + " - " + String.format("%.0f", price) + "₮";
    }
}
