package onlineshop;

/**
 * OnlineShopException - Алдаа боловсруулалтын класс
 * Системийн тусгай алдааг барих зорилготой
 */
public class OnlineShopException extends Exception {
    private static final long serialVersionUID = 1L;

    private String errorCode;

    /**
     * Байгуулагч функц (Constructor)
     */
    public OnlineShopException(String message) {
        super(message);
        this.errorCode = "GENERAL_ERROR";
    }

    public OnlineShopException(String message, String errorCode) {
        super(message);
        this.errorCode = errorCode;
    }

    public OnlineShopException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = "SYSTEM_ERROR";
    }

    public String getErrorCode() {
        return errorCode;
    }

    /**
     * Дахин тодорхойлох функц (Override)
     */
    @Override
    public String toString() {
        return "OnlineShopException[" + errorCode + "]: " + getMessage();
    }
}
