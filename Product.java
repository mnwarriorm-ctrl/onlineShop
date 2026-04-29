package onlineshop;

import java.io.Serializable;

/**
 * Product - Барааны Abstract класс
 * Бүх барааны үндсэн класс
 */
public abstract class Product implements Serializable, Comparable<Product> {
    private static final long serialVersionUID = 1L;

    protected int productId;
    protected String name;
    protected double price;
    protected int stockQuantity;

    /**
     * Байгуулагч функц (Constructor)
     */
    public Product(int productId, String name, double price, int stockQuantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    /**
     * Мэдээлэл харуулах - Abstract метод
     */
    public abstract String getDetails();

    /**
     * Үлдэгдэл шинэчлэх
     * @param quantity Шинэ тоо
     */
    public void updateStock(int quantity) throws OnlineShopException {
        if (quantity < 0) {
            throw new OnlineShopException("Үлдэгдэл тоо 0-ээс бага байж болохгүй!");
        }
        this.stockQuantity = quantity;
    }

    /**
     * Эрэмбэлэлтийн алгоритмд ашиглах - үнээр харьцуулах
     */
    @Override
    public int compareTo(Product other) {
        return Double.compare(this.price, other.price);
    }

    // Getter, Setter
    public int getProductId() { return productId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getStockQuantity() { return stockQuantity; }

    /**
     * Дахин тодорхойлох функц (Override)
     */
    @Override
    public String toString() {
        return name + " - " + String.format("%.0f", price) + "₮";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Product)) return false;
        Product other = (Product) obj;
        return this.productId == other.productId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(productId);
    }
}
