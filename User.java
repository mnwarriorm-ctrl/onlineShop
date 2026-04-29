package onlineshop;

import java.io.Serializable;

/**
 * User - Хэрэглэгчийн Abstract класс
 * Бүх хэрэглэгчдийн үндсэн класс
 */
public abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String id;
    protected String username;
    protected String password;

    /**
     * Байгуулагч функц (Constructor)
     */
    public User(String id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    /**
     * Системд нэвтрэх
     * @param inputPassword Оруулсан нууц үг
     * @return Нэвтэрсэн эсэх
     */
    public boolean login(String inputPassword) {
        return this.password.equals(inputPassword);
    }

    /**
     * Системээс гарах
     */
    public void logout() {
        System.out.println(username + " системээс гарлаа.");
    }

    // Getter, Setter методууд
    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    /**
     * Дахин тодорхойлох функц (Override)
     */
    @Override
    public String toString() {
        return "User{id='" + id + "', username='" + username + "'}";
    }
}
