package onlineshop;

/**
 * Payable Interface - Төлбөр төлөх интерфэйс
 * OOP шаардлагын дагуу Interface ашиглах
 */
public interface Payable {
    /**
     * Төлбөр төлөх үйлдэл
     * @param amount Төлөх дүн
     * @return Амжилттай эсэх
     */
    boolean processPayment(double amount);

    /**
     * Нийт дүн авах
     * @return Нийт дүн
     */
    double getTotalAmount();
}
