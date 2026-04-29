package onlineshop;

import java.io.*;
import java.util.*;

/**
 * OnlineShopSystem - Үндсэн систем
 * Файлтай ажиллах, хайлт, эрэмбэлэлт хийх
 * Searchable интерфэйс хэрэгжүүлнэ
 */
public class OnlineShopSystem implements Searchable<Product> {
    private static final String PRODUCTS_FILE = "data/products.dat";
    private static final String USERS_FILE = "data/users.dat";
    private static final String ORDERS_FILE = "data/orders.dat";

    private List<Product> productList;
    private List<User> userList;
    private List<Order> orderList;
    private User currentUser;

    /**
     * Байгуулагч функц (Constructor)
     */
    public OnlineShopSystem() {
        this.productList = new ArrayList<>();
        this.userList = new ArrayList<>();
        this.orderList = new ArrayList<>();

        // data хавтас үүсгэх
        new File("data").mkdirs();

        // Файлаас өгөгдөл унших
        loadData();

        // Анх удаа ажиллаж байвал жишээ өгөгдөл нэмэх
        if (productList.isEmpty()) {
            initializeSampleData();
        }
    }

    /**
     * Жишээ өгөгдөл оруулах
     */
    private void initializeSampleData() {
        try {
            // Бараанууд
            productList.add(new Electronics(1, "iPhone 15 Pro", 3500000, 10, 12, "Apple"));
            productList.add(new Electronics(2, "Samsung Galaxy S24", 2800000, 15, 12, "Samsung"));
            productList.add(new Electronics(3, "MacBook Air M3", 5200000, 5, 24, "Apple"));
            productList.add(new Electronics(4, "Sony Headphones WH-1000XM5", 980000, 20, 12, "Sony"));
            productList.add(new Electronics(5, "iPad Pro 12.9", 2100000, 8, 12, "Apple"));
            productList.add(new Clothing(6, "Монгол Дэл", 450000, 30, "XL", "Цэнхэр"));
            productList.add(new Clothing(7, "Cashmere Sweater", 320000, 25, "M", "Цагаан"));
            productList.add(new Clothing(8, "Тэмэлзсэн Хантааз", 180000, 40, "L", "Хар"));

            // Хэрэглэгч
            userList.add(new Customer("C001", "bataa", "1234", "Улаанбаатар, СБД 5-р хороо"));
            userList.add(new Customer("C002", "munkh", "5678", "Улаанбаатар, БЗД 3-р хороо"));
            userList.add(new Customer("C003", "sara", "9999", "Улаанбаатар, ХУД 1-р хороо"));

            saveData();
        } catch (Exception e) {
            System.err.println("Жишээ өгөгдөл оруулахад алдаа гарлаа: " + e.getMessage());
        }
    }

    /**
     * Файл руу хадгалах (File I/O - Output)
     */
    public void saveData() {
        saveProducts();
        saveUsers();
        saveOrders();
    }

    private void saveProducts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(PRODUCTS_FILE))) {
            oos.writeObject(productList);
        } catch (IOException e) {
            System.err.println("Бараа хадгалахад алдаа: " + e.getMessage());
        }
    }

    private void saveUsers() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(USERS_FILE))) {
            oos.writeObject(userList);
        } catch (IOException e) {
            System.err.println("Хэрэглэгч хадгалахад алдаа: " + e.getMessage());
        }
    }

    private void saveOrders() {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream(ORDERS_FILE))) {
            oos.writeObject(orderList);
        } catch (IOException e) {
            System.err.println("Захиалга хадгалахад алдаа: " + e.getMessage());
        }
    }

    /**
     * Файлаас унших (File I/O - Input)
     */
    @SuppressWarnings("unchecked")
    public void loadData() {
        // Бараа унших
        File productsFile = new File(PRODUCTS_FILE);
        if (productsFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream(PRODUCTS_FILE))) {
                productList = (List<Product>) ois.readObject();
            } catch (Exception e) {
                System.err.println("Бараа уншихад алдаа: " + e.getMessage());
                productList = new ArrayList<>();
            }
        }

        // Хэрэглэгч унших
        File usersFile = new File(USERS_FILE);
        if (usersFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream(USERS_FILE))) {
                userList = (List<User>) ois.readObject();
            } catch (Exception e) {
                System.err.println("Хэрэглэгч уншихад алдаа: " + e.getMessage());
                userList = new ArrayList<>();
            }
        }

        // Захиалга унших
        File ordersFile = new File(ORDERS_FILE);
        if (ordersFile.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(
                    new FileInputStream(ORDERS_FILE))) {
                orderList = (List<Order>) ois.readObject();
            } catch (Exception e) {
                System.err.println("Захиалга уншихад алдаа: " + e.getMessage());
                orderList = new ArrayList<>();
            }
        }
    }

    /**
     * Searchable интерфэйс - Нэрээр хайх (Linear Search)
     * @param name Хайх нэр
     * @return Олдсон бараа
     */
    @Override
    public Product searchByName(String name) {
        for (Product p : productList) {
            if (p.getName().toLowerCase().contains(name.toLowerCase())) {
                return p;
            }
        }
        return null;
    }

    /**
     * Нэрээр олон бараа хайх
     */
    public List<Product> searchProducts(String keyword) {
        List<Product> results = new ArrayList<>();
        for (Product p : productList) {
            if (p.getName().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(p);
            }
        }
        return results;
    }

    /**
     * Searchable интерфэйс - Бүгдийг авах
     */
    @Override
    public List<Product> getAll() {
        return new ArrayList<>(productList);
    }

    /**
     * Эрэмбэлэлт - Үнээр эрэмбэлэх (Bubble Sort)
     */
    public List<Product> sortByPrice() {
        List<Product> sorted = new ArrayList<>(productList);
        int n = sorted.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (sorted.get(j).getPrice() > sorted.get(j + 1).getPrice()) {
                    Product temp = sorted.get(j);
                    sorted.set(j, sorted.get(j + 1));
                    sorted.set(j + 1, temp);
                }
            }
        }
        return sorted;
    }

    /**
     * Эрэмбэлэлт - Нэрээр эрэмбэлэх
     */
    public List<Product> sortByName() {
        List<Product> sorted = new ArrayList<>(productList);
        sorted.sort(Comparator.comparing(Product::getName));
        return sorted;
    }

    /**
     * Нэвтрэх
     */
    public User login(String username, String password) throws OnlineShopException {
        for (User u : userList) {
            if (u.getUsername().equals(username)) {
                if (u.login(password)) {
                    this.currentUser = u;
                    return u;
                } else {
                    throw new OnlineShopException("Нууц үг буруу байна!", "AUTH_ERROR");
                }
            }
        }
        throw new OnlineShopException("Хэрэглэгч олдсонгүй: " + username, "USER_NOT_FOUND");
    }

    /**
     * Бүртгэл
     */
    public void registerCustomer(String id, String username, String password, String address)
            throws OnlineShopException {
        for (User u : userList) {
            if (u.getUsername().equals(username)) {
                throw new OnlineShopException("Нэвтрэх нэр аль хэдийн бүртгэлтэй байна!", "DUPLICATE_USER");
            }
        }
        Customer customer = new Customer(id, username, password, address);
        userList.add(customer);
        saveUsers();
    }

    /**
     * Бараа нэмэх
     */
    public void addProduct(Product p) throws OnlineShopException {
        for (Product existing : productList) {
            if (existing.getProductId() == p.getProductId()) {
                throw new OnlineShopException("Барааны код давхцаж байна: " + p.getProductId());
            }
        }
        productList.add(p);
        saveProducts();
    }

    /**
     * Захиалга нэмэх
     */
    public void addOrder(Order order) {
        orderList.add(order);
        saveOrders();
    }

    /**
     * Захиалга авах
     */
    public List<Order> getOrdersForCustomer(Customer customer) {
        List<Order> result = new ArrayList<>();
        for (Order o : orderList) {
            if (o.getCustomer().getId().equals(customer.getId())) {
                result.add(o);
            }
        }
        return result;
    }

    // Getter методууд
    public List<Product> getProductList() { return productList; }
    public List<User> getUserList() { return userList; }
    public List<Order> getOrderList() { return orderList; }
    public User getCurrentUser() { return currentUser; }
    public void setCurrentUser(User user) { this.currentUser = user; }
}
