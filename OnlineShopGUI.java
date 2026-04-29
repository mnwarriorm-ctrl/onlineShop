package onlineshop;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

/**
 * OnlineShopGUI - Графикийн интерфэйс (GUI)
 * Java Swing ашигласан Online Дэлгүүрийн систем
 */
public class OnlineShopGUI extends JFrame {
    private OnlineShopSystem system;
    private Customer currentCustomer;

    // Өнгөний тодорхойлолт
    private static final Color PRIMARY = new Color(0, 122, 204);
    private static final Color PRIMARY_DARK = new Color(0, 90, 160);
    private static final Color SUCCESS = new Color(40, 167, 69);
    private static final Color DANGER = new Color(220, 53, 69);
    private static final Color WARNING = new Color(255, 193, 7);
    private static final Color BG_LIGHT = new Color(245, 247, 250);
    private static final Color CARD_BG = Color.WHITE;
    private static final Color TEXT_DARK = new Color(30, 30, 30);
    private static final Color TEXT_MUTED = new Color(108, 117, 125);

    private JPanel mainPanel;
    private CardLayout cardLayout;

    // Panels
    private JPanel loginPanel;
    private JPanel shopPanel;
    private JPanel cartPanel;
    private JPanel ordersPanel;

    // Shop panel components
    private JTable productTable;
    private DefaultTableModel productTableModel;
    private JLabel cartCountLabel;
    private JLabel cartTotalLabel;
    private JLabel welcomeLabel;

    // Cart panel components
    private JTable cartTable;
    private DefaultTableModel cartTableModel;
    private JLabel cartSummaryLabel;

    public OnlineShopGUI() {
        system = new OnlineShopSystem();
        initializeFrame();
        createLoginPanel();
        createShopPanel();
        createCartPanel();
        createOrdersPanel();

        cardLayout.show(mainPanel, "login");
        setVisible(true);
    }

    /**
     * Frame тохиргоо
     */
    private void initializeFrame() {
        setTitle("🛒 Online Дэлгүүр - F.CSM202 OOP Бие Даалт");
        setSize(1100, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(900, 600));

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(BG_LIGHT);
        add(mainPanel);
    }

    /**
     * Нэвтрэх панел
     */
    private void createLoginPanel() {
        loginPanel = new JPanel(new GridBagLayout());
        loginPanel.setBackground(BG_LIGHT);

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD_BG);
        card.setBorder(new CompoundBorder(
            new LineBorder(new Color(220, 220, 220), 1, true),
            new EmptyBorder(40, 50, 40, 50)
        ));
        card.setMaximumSize(new Dimension(420, 500));

        // Лого/Гарчиг
        JLabel logoLabel = new JLabel("🛒");
        logoLabel.setFont(new Font("Dialog", Font.PLAIN, 56));
        logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel titleLabel = new JLabel("Online Дэлгүүр");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(TEXT_DARK);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("OOP Бие Даалтын Систем");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitleLabel.setForeground(TEXT_MUTED);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Оролтын талбарууд
        JLabel userLabel = createFieldLabel("Нэвтрэх нэр");
        JTextField usernameField = createTextField("Нэвтрэх нэрээ оруулна уу");

        JLabel passLabel = createFieldLabel("Нууц үг");
        JPasswordField passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBorder(new CompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));

        // Алдааны label
        JLabel errorLabel = new JLabel(" ");
        errorLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        errorLabel.setForeground(DANGER);
        errorLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Нэвтрэх товч
        JButton loginBtn = createButton("Нэвтрэх", PRIMARY, Color.WHITE);
        loginBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));

        // Бүртгэл товч
        JButton registerBtn = createOutlineButton("Шинэ бүртгэл үүсгэх");
        registerBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        registerBtn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));

        // Хурдан нэвтрэх (Demo)
        JPanel demoPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 4, 0));
        demoPanel.setBackground(CARD_BG);
        JLabel demoLabel = new JLabel("Demo хэрэглэгч:");
        demoLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        demoLabel.setForeground(TEXT_MUTED);
        JButton quickBtn = new JButton("bataa / 1234");
        quickBtn.setFont(new Font("Arial", Font.PLAIN, 11));
        quickBtn.setForeground(PRIMARY);
        quickBtn.setBorder(BorderFactory.createEmptyBorder());
        quickBtn.setContentAreaFilled(false);
        quickBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        quickBtn.addActionListener(e -> {
            usernameField.setText("bataa");
            passwordField.setText("1234");
        });
        demoPanel.add(demoLabel);
        demoPanel.add(quickBtn);

        // Нэвтрэх үйлдэл
        ActionListener loginAction = e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());
            try {
                User user = system.login(username, password);
                if (user instanceof Customer) {
                    currentCustomer = (Customer) user;
                    welcomeLabel.setText("Сайн байна уу, " + user.getUsername() + "! 👋");
                    refreshProductTable();
                    cardLayout.show(mainPanel, "shop");
                    errorLabel.setText(" ");
                }
            } catch (OnlineShopException ex) {
                errorLabel.setText("⚠ " + ex.getMessage());
                passwordField.setText("");
            }
        };

        loginBtn.addActionListener(loginAction);
        passwordField.addActionListener(loginAction);

        registerBtn.addActionListener(e -> showRegisterDialog());

        // Бүрдүүлэх
        card.add(logoLabel);
        card.add(Box.createVerticalStrut(8));
        card.add(titleLabel);
        card.add(Box.createVerticalStrut(4));
        card.add(subtitleLabel);
        card.add(Box.createVerticalStrut(28));
        card.add(userLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(usernameField);
        card.add(Box.createVerticalStrut(14));
        card.add(passLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(passwordField);
        card.add(Box.createVerticalStrut(6));
        card.add(errorLabel);
        card.add(Box.createVerticalStrut(6));
        card.add(loginBtn);
        card.add(Box.createVerticalStrut(10));
        card.add(registerBtn);
        card.add(Box.createVerticalStrut(16));
        card.add(demoPanel);

        loginPanel.add(card);
        mainPanel.add(loginPanel, "login");
    }

    /**
     * Дэлгүүрийн панел
     */
    private void createShopPanel() {
        shopPanel = new JPanel(new BorderLayout());
        shopPanel.setBackground(BG_LIGHT);

        // Header
        JPanel header = createHeader();
        shopPanel.add(header, BorderLayout.NORTH);

        // Зүүн: бараа жагсаалт
        JPanel productPanel = new JPanel(new BorderLayout());
        productPanel.setBackground(CARD_BG);
        productPanel.setBorder(new CompoundBorder(
            new EmptyBorder(12, 12, 6, 6),
            new LineBorder(new Color(220, 220, 220), 1, true)
        ));

        // Хайлтын bar
        JPanel searchBar = new JPanel(new BorderLayout(8, 0));
        searchBar.setBackground(CARD_BG);
        searchBar.setBorder(new EmptyBorder(12, 14, 12, 14));

        JLabel searchTitle = new JLabel("📦 Барааны жагсаалт");
        searchTitle.setFont(new Font("Arial", Font.BOLD, 15));
        searchTitle.setForeground(TEXT_DARK);

        JTextField searchField = createTextField("Бараа хайх...");
        searchField.setMaximumSize(new Dimension(200, 34));
        searchField.setPreferredSize(new Dimension(180, 34));

        JButton searchBtn = createSmallButton("🔍 Хайх", PRIMARY, Color.WHITE);
        JButton sortPriceBtn = createSmallButton("💰 Үнээр", new Color(102, 102, 204), Color.WHITE);
        JButton sortNameBtn = createSmallButton("🔤 Нэрээр", new Color(102, 153, 102), Color.WHITE);
        JButton showAllBtn = createSmallButton("↺ Бүгд", TEXT_MUTED, Color.WHITE);

        JPanel searchRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        searchRight.setBackground(CARD_BG);
        searchRight.add(searchField);
        searchRight.add(searchBtn);
        searchRight.add(sortPriceBtn);
        searchRight.add(sortNameBtn);
        searchRight.add(showAllBtn);

        searchBar.add(searchTitle, BorderLayout.WEST);
        searchBar.add(searchRight, BorderLayout.EAST);

        // Бараа хүснэгт
        String[] cols = {"#", "Нэр", "Төрөл", "Үнэ (₮)", "Үлдэгдэл", "Дэлгэрэнгүй"};
        productTableModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        productTable = new JTable(productTableModel);
        styleTable(productTable);
        productTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        productTable.getColumnModel().getColumn(1).setPreferredWidth(200);
        productTable.getColumnModel().getColumn(2).setPreferredWidth(90);
        productTable.getColumnModel().getColumn(3).setPreferredWidth(100);
        productTable.getColumnModel().getColumn(4).setPreferredWidth(70);
        productTable.getColumnModel().getColumn(5).setPreferredWidth(120);

        JScrollPane scrollPane = new JScrollPane(productTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getViewport().setBackground(CARD_BG);

        // Сагсанд нэмэх товч
        JPanel addToCartPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 10));
        addToCartPanel.setBackground(CARD_BG);
        JButton addToCartBtn = createButton("🛒 Сагсанд нэмэх", SUCCESS, Color.WHITE);
        JButton viewDetailsBtn = createButton("ℹ Дэлгэрэнгүй", new Color(23, 162, 184), Color.WHITE);
        addToCartPanel.add(viewDetailsBtn);
        addToCartPanel.add(addToCartBtn);

        productPanel.add(searchBar, BorderLayout.NORTH);
        productPanel.add(scrollPane, BorderLayout.CENTER);
        productPanel.add(addToCartPanel, BorderLayout.SOUTH);

        // Баруун: сагс хэсэг
        JPanel sidePanel = new JPanel(new BorderLayout());
        sidePanel.setBackground(BG_LIGHT);
        sidePanel.setPreferredSize(new Dimension(280, 0));

        JPanel cartSideCard = new JPanel(new BorderLayout());
        cartSideCard.setBackground(CARD_BG);
        cartSideCard.setBorder(new CompoundBorder(
            new EmptyBorder(12, 6, 12, 12),
            new LineBorder(new Color(220, 220, 220), 1, true)
        ));

        JLabel cartTitle = new JLabel("  🛒 Миний сагс");
        cartTitle.setFont(new Font("Arial", Font.BOLD, 15));
        cartTitle.setForeground(TEXT_DARK);
        cartTitle.setOpaque(true);
        cartTitle.setBackground(new Color(240, 244, 255));
        cartTitle.setBorder(new EmptyBorder(12, 14, 12, 14));

        // Сагсны хүснэгт
        String[] cartCols = {"Нэр", "Үнэ"};
        cartTableModel = new DefaultTableModel(cartCols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        cartTable = new JTable(cartTableModel);
        styleTable(cartTable);
        cartTable.setRowHeight(30);

        JScrollPane cartScroll = new JScrollPane(cartTable);
        cartScroll.setBorder(BorderFactory.createEmptyBorder());

        cartSummaryLabel = new JLabel("  Нийт: 0₮");
        cartSummaryLabel.setFont(new Font("Arial", Font.BOLD, 14));
        cartSummaryLabel.setForeground(PRIMARY);
        cartSummaryLabel.setBorder(new EmptyBorder(8, 14, 4, 14));

        JPanel cartActions = new JPanel(new GridLayout(2, 1, 0, 6));
        cartActions.setBackground(CARD_BG);
        cartActions.setBorder(new EmptyBorder(6, 12, 12, 12));

        JButton checkoutBtn = createButton("💳 Захиалга хийх", SUCCESS, Color.WHITE);
        JButton removeBtn = createButton("🗑 Сагснаас хасах", DANGER, Color.WHITE);

        cartActions.add(checkoutBtn);
        cartActions.add(removeBtn);

        cartSideCard.add(cartTitle, BorderLayout.NORTH);
        cartSideCard.add(cartScroll, BorderLayout.CENTER);
        cartSideCard.add(cartSummaryLabel, BorderLayout.SOUTH);

        sidePanel.add(cartSideCard, BorderLayout.CENTER);
        sidePanel.add(cartActions, BorderLayout.SOUTH);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, productPanel, sidePanel);
        splitPane.setDividerLocation(790);
        splitPane.setDividerSize(1);
        splitPane.setBorder(null);

        shopPanel.add(splitPane, BorderLayout.CENTER);

        // Event handlers
        searchBtn.addActionListener(e -> {
            String keyword = searchField.getText().trim();
            if (!keyword.isEmpty() && !keyword.equals("Бараа хайх...")) {
                List<Product> results = system.searchProducts(keyword);
                loadProductsToTable(results);
            }
        });

        searchField.addActionListener(e -> searchBtn.doClick());

        sortPriceBtn.addActionListener(e -> loadProductsToTable(system.sortByPrice()));
        sortNameBtn.addActionListener(e -> loadProductsToTable(system.sortByName()));
        showAllBtn.addActionListener(e -> refreshProductTable());

        addToCartBtn.addActionListener(e -> {
            int row = productTable.getSelectedRow();
            if (row < 0) {
                showMessage("Сагсанд нэмэх барааг сонгоно уу.", "Анхааруулга", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int productId = (int) productTableModel.getValueAt(row, 0);
            Product selected = findProductById(productId);
            if (selected != null) {
                try {
                    currentCustomer.addToCart(selected);
                    refreshCartSide();
                    showSuccessToast("✓ " + selected.getName() + " сагсанд нэмэгдлээ!");
                } catch (OnlineShopException ex) {
                    showMessage(ex.getMessage(), "Алдаа", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        viewDetailsBtn.addActionListener(e -> {
            int row = productTable.getSelectedRow();
            if (row < 0) {
                showMessage("Бараа сонгоно уу.", "Анхааруулга", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int productId = (int) productTableModel.getValueAt(row, 0);
            Product selected = findProductById(productId);
            if (selected != null) {
                showMessage(selected.getDetails(), "📦 " + selected.getName(), JOptionPane.INFORMATION_MESSAGE);
            }
        });

        removeBtn.addActionListener(e -> {
            int row = cartTable.getSelectedRow();
            if (row < 0) {
                showMessage("Хасах барааг сонгоно уу.", "Анхааруулга", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String productName = (String) cartTableModel.getValueAt(row, 0);
            List<Product> cartItems = currentCustomer.getCart().getItems();
            for (Product p : cartItems) {
                if (p.getName().equals(productName)) {
                    currentCustomer.getCart().removeItem(p);
                    break;
                }
            }
            refreshCartSide();
        });

        checkoutBtn.addActionListener(e -> {
            if (currentCustomer.getCart().isEmpty()) {
                showMessage("Сагс хоосон байна!", "Анхааруулга", JOptionPane.WARNING_MESSAGE);
                return;
            }
            showCheckoutDialog();
        });

        mainPanel.add(shopPanel, "shop");
    }

    /**
     * Захиалга панел (Orders)
     */
    private void createOrdersPanel() {
        ordersPanel = new JPanel(new BorderLayout());
        ordersPanel.setBackground(BG_LIGHT);

        JPanel header = createHeader();
        ordersPanel.add(header, BorderLayout.NORTH);

        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(CARD_BG);
        content.setBorder(new EmptyBorder(16, 16, 16, 16));

        JLabel title = new JLabel("📋 Миний захиалгууд");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(TEXT_DARK);
        title.setBorder(new EmptyBorder(0, 0, 14, 0));

        String[] cols = {"#", "Огноо", "Бараа тоо", "Нийт дүн", "Төлөв", "Дэлгэрэнгүй"};
        DefaultTableModel orderModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };

        JTable orderTable = new JTable(orderModel);
        styleTable(orderTable);

        JScrollPane scroll = new JScrollPane(orderTable);
        scroll.setBorder(new LineBorder(new Color(220, 220, 220), 1));

        JButton backBtn = createButton("← Буцах", PRIMARY, Color.WHITE);
        JButton detailBtn = createButton("📄 Дэлгэрэнгүй", new Color(23, 162, 184), Color.WHITE);
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btnPanel.setBackground(CARD_BG);
        btnPanel.add(detailBtn);
        btnPanel.add(backBtn);

        content.add(title, BorderLayout.NORTH);
        content.add(scroll, BorderLayout.CENTER);
        content.add(btnPanel, BorderLayout.SOUTH);

        ordersPanel.add(content, BorderLayout.CENTER);

        backBtn.addActionListener(e -> cardLayout.show(mainPanel, "shop"));

        detailBtn.addActionListener(e -> {
            int row = orderTable.getSelectedRow();
            if (row < 0) return;
            List<Order> orders = system.getOrdersForCustomer(currentCustomer);
            if (row < orders.size()) {
                showMessage(orders.get(row).getFullDetails(), "Захиалга дэлгэрэнгүй", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Orders-д шилжихэд шинэчлэх
        mainPanel.addContainerListener(new java.awt.event.ContainerAdapter() {});

        ordersPanel.putClientProperty("refreshAction", (Runnable) () -> {
            orderModel.setRowCount(0);
            List<Order> orders = system.getOrdersForCustomer(currentCustomer);
            for (Order o : orders) {
                orderModel.addRow(new Object[]{
                    "#" + o.getOrderId(),
                    o.getOrderDate(),
                    o.getProducts().size() + " бараа",
                    String.format("%.0f₮", o.getTotalAmount()),
                    o.getStatus(),
                    "Харах"
                });
            }
            if (orders.isEmpty()) {
                orderModel.addRow(new Object[]{"", "Захиалга байхгүй байна", "", "", "", ""});
            }
        });

        mainPanel.add(ordersPanel, "orders");
    }

    /**
     * Header үүсгэх
     */
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PRIMARY);
        header.setBorder(new EmptyBorder(10, 16, 10, 16));
        header.setPreferredSize(new Dimension(0, 56));

        JLabel logoLabel = new JLabel("🛒 Online Дэлгүүр");
        logoLabel.setFont(new Font("Arial", Font.BOLD, 17));
        logoLabel.setForeground(Color.WHITE);

        welcomeLabel = new JLabel("");
        welcomeLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        welcomeLabel.setForeground(new Color(200, 220, 255));

        cartCountLabel = new JLabel("Сагс: 0");
        cartCountLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        cartCountLabel.setForeground(Color.WHITE);

        cartTotalLabel = new JLabel(" | 0₮");
        cartTotalLabel.setFont(new Font("Arial", Font.BOLD, 13));
        cartTotalLabel.setForeground(WARNING);

        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        leftPanel.setOpaque(false);
        leftPanel.add(logoLabel);
        leftPanel.add(welcomeLabel);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        rightPanel.setOpaque(false);
        rightPanel.add(cartCountLabel);
        rightPanel.add(cartTotalLabel);

        JButton ordersNavBtn = createSmallButton("📋 Захиалга", new Color(0, 100, 180), Color.WHITE);
        JButton logoutBtn = createSmallButton("🚪 Гарах", DANGER, Color.WHITE);

        rightPanel.add(Box.createHorizontalStrut(10));
        rightPanel.add(ordersNavBtn);
        rightPanel.add(logoutBtn);

        header.add(leftPanel, BorderLayout.WEST);
        header.add(rightPanel, BorderLayout.EAST);

        ordersNavBtn.addActionListener(e -> {
            if (currentCustomer != null) {
                Runnable refresh = (Runnable) ordersPanel.getClientProperty("refreshAction");
                if (refresh != null) refresh.run();
                cardLayout.show(mainPanel, "orders");
            }
        });

        logoutBtn.addActionListener(e -> {
            if (currentCustomer != null) {
                currentCustomer.logout();
                currentCustomer = null;
                system.setCurrentUser(null);
            }
            cardLayout.show(mainPanel, "login");
        });

        return header;
    }

    /**
     * Checkout dialog
     */
    private void showCheckoutDialog() {
        JDialog dialog = new JDialog(this, "💳 Захиалга баталгаажуулах", true);
        dialog.setSize(420, 360);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(24, 28, 16, 28));
        content.setBackground(CARD_BG);

        JLabel title = new JLabel("Захиалгын дэлгэрэнгүй");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextArea summary = new JTextArea(currentCustomer.getCart().toString());
        summary.setFont(new Font("Monospaced", Font.PLAIN, 13));
        summary.setEditable(false);
        summary.setBackground(BG_LIGHT);
        summary.setBorder(new EmptyBorder(10, 10, 10, 10));
        JScrollPane summaryScroll = new JScrollPane(summary);
        summaryScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        summaryScroll.setPreferredSize(new Dimension(360, 150));
        summaryScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        JLabel totalLabel = new JLabel(String.format("Нийт төлөх: %.0f₮",
            currentCustomer.getCart().calculateTotal()));
        totalLabel.setFont(new Font("Arial", Font.BOLD, 15));
        totalLabel.setForeground(SUCCESS);
        totalLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btnRow.setBackground(CARD_BG);
        btnRow.setAlignmentX(Component.LEFT_ALIGNMENT);

        JButton cancelBtn = createOutlineButton("Буцах");
        JButton confirmBtn = createButton("✓ Баталгаажуулах", SUCCESS, Color.WHITE);

        btnRow.add(cancelBtn);
        btnRow.add(confirmBtn);

        content.add(title);
        content.add(Box.createVerticalStrut(12));
        content.add(summaryScroll);
        content.add(Box.createVerticalStrut(10));
        content.add(totalLabel);
        content.add(Box.createVerticalStrut(16));
        content.add(btnRow);

        dialog.add(content, BorderLayout.CENTER);

        cancelBtn.addActionListener(e -> dialog.dispose());

        confirmBtn.addActionListener(e -> {
            try {
                Order order = currentCustomer.checkout();
                order.processPayment(order.getTotalAmount());
                system.addOrder(order);
                refreshCartSide();
                dialog.dispose();
                showMessage(
                    "✅ Захиалга амжилттай баталгаажлаа!\n\n" + order.getFullDetails(),
                    "Захиалга амжилттай", JOptionPane.INFORMATION_MESSAGE
                );
            } catch (OnlineShopException ex) {
                showMessage(ex.getMessage(), "Алдаа", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.setVisible(true);
    }

    /**
     * Бүртгэлийн dialog
     */
    private void showRegisterDialog() {
        JDialog dialog = new JDialog(this, "👤 Шинэ бүртгэл", true);
        dialog.setSize(400, 380);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(24, 28, 16, 28));
        content.setBackground(CARD_BG);

        JLabel title = new JLabel("Шинэ хэрэглэгч бүртгэх");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField idField = createTextField("Жишээ: C004");
        JTextField usernameField = createTextField("Нэвтрэх нэр");
        JPasswordField passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBorder(new CompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        passwordField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        JTextField addressField = createTextField("Хот, Дүүрэг, Хороо...");

        JLabel errorLabel = new JLabel(" ");
        errorLabel.setForeground(DANGER);
        errorLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        btnRow.setBackground(CARD_BG);
        JButton cancelBtn = createOutlineButton("Буцах");
        JButton registerBtn = createButton("✓ Бүртгэх", PRIMARY, Color.WHITE);
        btnRow.add(cancelBtn);
        btnRow.add(registerBtn);

        content.add(title);
        content.add(Box.createVerticalStrut(14));
        content.add(createFieldLabel("Хэрэглэгчийн ID"));
        content.add(Box.createVerticalStrut(5));
        content.add(idField);
        content.add(Box.createVerticalStrut(10));
        content.add(createFieldLabel("Нэвтрэх нэр"));
        content.add(Box.createVerticalStrut(5));
        content.add(usernameField);
        content.add(Box.createVerticalStrut(10));
        content.add(createFieldLabel("Нууц үг"));
        content.add(Box.createVerticalStrut(5));
        content.add(passwordField);
        content.add(Box.createVerticalStrut(10));
        content.add(createFieldLabel("Хаяг"));
        content.add(Box.createVerticalStrut(5));
        content.add(addressField);
        content.add(Box.createVerticalStrut(8));
        content.add(errorLabel);
        content.add(Box.createVerticalStrut(4));
        content.add(btnRow);

        dialog.add(content, BorderLayout.CENTER);
        cancelBtn.addActionListener(e -> dialog.dispose());

        registerBtn.addActionListener(e -> {
            try {
                String id = idField.getText().trim();
                String username = usernameField.getText().trim();
                String password = new String(passwordField.getPassword());
                String address = addressField.getText().trim();

                if (id.isEmpty() || username.isEmpty() || password.isEmpty() || address.isEmpty()) {
                    errorLabel.setText("⚠ Бүх талбарыг бөглөнө үү!");
                    return;
                }

                system.registerCustomer(id, username, password, address);
                dialog.dispose();
                showMessage("✅ Бүртгэл амжилттай үүслээ!\nНэвтрэх нэр: " + username,
                    "Бүртгэл амжилттай", JOptionPane.INFORMATION_MESSAGE);
            } catch (OnlineShopException ex) {
                errorLabel.setText("⚠ " + ex.getMessage());
            }
        });

        dialog.setVisible(true);
    }

    // ---- Helper методууд ----

    private void refreshProductTable() {
        loadProductsToTable(system.getProductList());
    }

    private void loadProductsToTable(List<Product> products) {
        productTableModel.setRowCount(0);
        for (Product p : products) {
            String type = (p instanceof Electronics) ? "Цахилгаан" : "Хувцас";
            String detail = (p instanceof Electronics)
                ? ((Electronics) p).getBrand()
                : ((Clothing) p).getSize() + " / " + ((Clothing) p).getColor();
            productTableModel.addRow(new Object[]{
                p.getProductId(),
                p.getName(),
                type,
                String.format("%,.0f", p.getPrice()),
                p.getStockQuantity(),
                detail
            });
        }
    }

    private void refreshCartSide() {
        cartTableModel.setRowCount(0);
        if (currentCustomer != null) {
            for (Product p : currentCustomer.getCart().getItems()) {
                cartTableModel.addRow(new Object[]{
                    p.getName(),
                    String.format("%,.0f₮", p.getPrice())
                });
            }
            double total = currentCustomer.getCart().calculateTotal();
            cartSummaryLabel.setText(String.format("  Нийт: %,.0f₮", total));
            cartCountLabel.setText("Сагс: " + currentCustomer.getCart().getItemCount());
            cartTotalLabel.setText(String.format(" | %,.0f₮", total));
        }
    }

    private Product findProductById(int id) {
        for (Product p : system.getProductList()) {
            if (p.getProductId() == id) return p;
        }
        return null;
    }

    private void showSuccessToast(String msg) {
        JOptionPane pane = new JOptionPane(msg, JOptionPane.INFORMATION_MESSAGE);
        JDialog d = pane.createDialog(this, "✓ Амжилттай");
        d.setVisible(true);
    }

    private void showMessage(String msg, String title, int type) {
        JOptionPane.showMessageDialog(this, msg, title, type);
    }

    // ---- UI Helper методууд ----

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(TEXT_DARK);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    private JTextField createTextField(String placeholder) {
        JTextField field = new JTextField();
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBorder(new CompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            new EmptyBorder(8, 12, 8, 12)
        ));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        field.setForeground(TEXT_MUTED);
        field.setText(placeholder);
        field.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) {
                if (field.getText().equals(placeholder)) {
                    field.setText("");
                    field.setForeground(TEXT_DARK);
                }
            }
            @Override public void focusLost(FocusEvent e) {
                if (field.getText().isEmpty()) {
                    field.setText(placeholder);
                    field.setForeground(TEXT_MUTED);
                }
            }
        });
        return field;
    }

    private JButton createButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        btn.setOpaque(true);
        btn.addMouseListener(new MouseAdapter() {
            Color orig = bg;
            @Override public void mouseEntered(MouseEvent e) {
                btn.setBackground(bg.darker());
            }
            @Override public void mouseExited(MouseEvent e) {
                btn.setBackground(orig);
            }
        });
        return btn;
    }

    private JButton createSmallButton(String text, Color bg, Color fg) {
        JButton btn = createButton(text, bg, fg);
        btn.setFont(new Font("Arial", Font.PLAIN, 12));
        btn.setBorder(new EmptyBorder(5, 10, 5, 10));
        return btn;
    }

    private JButton createOutlineButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setBackground(Color.WHITE);
        btn.setForeground(PRIMARY);
        btn.setFocusPainted(false);
        btn.setBorder(new CompoundBorder(
            new LineBorder(PRIMARY, 1, true),
            new EmptyBorder(9, 18, 9, 18)
        ));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void styleTable(JTable table) {
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(34);
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(240, 240, 240));
        table.setSelectionBackground(new Color(210, 230, 255));
        table.setSelectionForeground(TEXT_DARK);
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Arial", Font.BOLD, 12));
        header.setBackground(new Color(240, 244, 255));
        header.setForeground(TEXT_DARK);
        header.setBorder(new LineBorder(new Color(220, 220, 220), 1));
        header.setPreferredSize(new Dimension(0, 36));
    }

    // ---- Cartpanel (unused - replaced by inline cart) ----
    private void createCartPanel() {
        cartPanel = new JPanel();
        mainPanel.add(cartPanel, "cart");
    }

    /**
     * Програм эхлүүлэх
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // Default look and feel ашиглах
            }
            new OnlineShopGUI();
        });
    }
}
