package onlineshop;

/**
 * Customer - Худалдан авагч класс
 * User классаас удамшина (Inheritance)
 */
public class Customer extends User {
    private static final long serialVersionUID = 1L;

    private String address;
    private Cart cart;  // Бүрдмэл харьцаа (Composition)

    /**
     * Байгуулагч функц (Constructor)
     */
    public Customer(String id, String username, String password, String address) {
        super(id, username, password);
        this.address = address;
        this.cart = new Cart();  // Cart нь Customer-тай хамт үүснэ
    }

    /**
     * Сагсанд бараа нэмэх
     * @param p Нэмэх бараа
     */
    public void addToCart(Product p) throws OnlineShopException {
        if (p == null) {
            throw new OnlineShopException("Бараа хоосон байна!");
        }
        if (p.getStockQuantity() <= 0) {
            throw new OnlineShopException("Бараа үлдэгдэл байхгүй: " + p.getName());
        }
        cart.addItem(p);
    }

    /**
     * Захиалга баталгаажуулах
     */
    public Order checkout() throws OnlineShopException {
        if (cart.getItems().isEmpty()) {
            throw new OnlineShopException("Сагс хоосон байна!");
        }
        Order order = new Order(this, cart.calculateTotal());
        cart.clear();
        return order;
    }

    // Getter, Setter
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public Cart getCart() { return cart; }

    /**
     * Дахин тодорхойлох функц (Override)
     */
    @Override
    public String toString() {
        return "Customer{id='" + id + "', username='" + username + "', address='" + address + "'}";
    }
}
