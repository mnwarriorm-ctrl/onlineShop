package onlineshop;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ArrayList;

/**
 * Order - Захиалгын класс
 * Customer-той Association харьцаатай
 * Payable интерфэйс хэрэгжүүлнэ
 */
public class Order implements Serializable, Payable {
    private static final long serialVersionUID = 1L;

    private static int orderCounter = 1;

    private int orderId;
    private String orderDate;
    private String status;
    private Customer customer;  // Association: Customer-тай холбоотой
    private List<Product> products;
    private double totalAmount;
    private boolean paid;

    public static final String STATUS_NEW = "Шинэ";
    public static final String STATUS_PAID = "Төлөгдсөн";
    public static final String STATUS_DELIVERED = "Хүргэгдсэн";

    /**
     * Байгуулагч функц (Constructor)
     */
    public Order(Customer customer, double totalAmount) {
        this.orderId = orderCounter++;
        this.customer = customer;
        this.totalAmount = totalAmount;
        this.products = new ArrayList<>(customer.getCart().getItems());
        this.status = STATUS_NEW;
        this.paid = false;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        this.orderDate = LocalDateTime.now().format(formatter);
    }

    /**
     * Payable интерфэйс хэрэгжүүлэх
     */
    @Override
    public boolean processPayment(double amount) {
        if (amount >= totalAmount) {
            this.status = STATUS_PAID;
            this.paid = true;
            return true;
        }
        return false;
    }

    @Override
    public double getTotalAmount() {
        return totalAmount;
    }

    /**
     * Хүргэлт баталгаажуулах
     */
    public void markDelivered() {
        if (paid) {
            this.status = STATUS_DELIVERED;
        }
    }

    // Getter, Setter
    public int getOrderId() { return orderId; }
    public String getOrderDate() { return orderDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Customer getCustomer() { return customer; }
    public List<Product> getProducts() { return products; }
    public boolean isPaid() { return paid; }

    /**
     * Дахин тодорхойлох функц (Override)
     */
    @Override
    public String toString() {
        return String.format("Захиалга #%d | %s | %s | %.0f₮",
            orderId, orderDate, status, totalAmount);
    }

    public String getFullDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Захиалгын дэлгэрэнгүй ===\n");
        sb.append("Дугаар: #").append(orderId).append("\n");
        sb.append("Огноо: ").append(orderDate).append("\n");
        sb.append("Хэрэглэгч: ").append(customer.getUsername()).append("\n");
        sb.append("Хаяг: ").append(customer.getAddress()).append("\n");
        sb.append("Төлөв: ").append(status).append("\n");
        sb.append("Барааны жагсаалт:\n");
        for (Product p : products) {
            sb.append("  - ").append(p.toString()).append("\n");
        }
        sb.append("Нийт дүн: ").append(String.format("%.0f", totalAmount)).append("₮\n");
        return sb.toString();
    }
}
