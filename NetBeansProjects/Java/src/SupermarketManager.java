import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.util.*;

public class SupermarketManager extends JFrame {
    private final List<Item> items = new ArrayList<>();
    private final List<Customer> customers = new ArrayList<>();
    private final List<PurchaseEntry> purchases = new ArrayList<>();

    // File names
    private final String ITEMS_FILE = "MH.TXT";
    private final String CUSTOMERS_FILE = "KH.TXT";
    private final String PURCHASES_FILE = "QLBH.TXT";

    // GUI components
    private DefaultTableModel itemsModel = new DefaultTableModel(new String[]{"ID", "Tên", "Nhóm", "Giá"}, 0);
    private DefaultTableModel customersModel = new DefaultTableModel(new String[]{"ID", "Họ tên", "Địa chỉ", "SĐT"}, 0);
    private DefaultTableModel purchasesModel = new DefaultTableModel(new String[]{"Mã KH", "Tên KH", "Mã MH", "Tên MH", "Số lượng"}, 0);

    private JTable itemsTable = new JTable(itemsModel);
    private JTable customersTable = new JTable(customersModel);
    private JTable purchasesTable = new JTable(purchasesModel);

    // ID generators (4-digit for items, 5-digit for customers)
    private int nextItemId = 1000; // sẽ hiển thị 4 chữ số
    private int nextCustomerId = 10000; // sẽ hiển thị 5 chữ số

    public SupermarketManager() {
        this.customers = new ArrayList<>();
        this.items = new ArrayList<>();
        setTitle("Quản lý bán hàng trong siêu thị");
        setSize(1000, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        loadAllFromFiles();
        buildUI();
    }

    // --- Data classes ---
    static class Item {
        String id; // 4 digits
        String name;
        String group;
        double price;

        Item(String id, String name, String group, double price) {
            this.id = id;
            this.name = name;
            this.group = group;
            this.price = price;
        }
    }

    static class Customer {
        String id; // 5 digits
        String name;
        String address;
        String phone;

        Customer(String id, String name, String address, String phone) {
            this.id = id;
            this.name = name;
            this.address = address;
            this.phone = phone;
        }
    }

    static class PurchaseEntry {
        String customerId;
        String itemId;
        int quantity;

        PurchaseEntry(String customerId, String itemId, int quantity) {
            this.customerId = customerId;
            this.itemId = itemId;
            this.quantity = quantity;
        }
    }

    // --- File IO ---
    private void loadAllFromFiles() {
        try {
            if (Files.exists(Paths.get(ITEMS_FILE))) loadItems();
            if (Files.exists(Paths.get(CUSTOMERS_FILE))) loadCustomers();
            if (Files.exists(Paths.get(PURCHASES_FILE))) loadPurchases();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi đọc file: " + e.getMessage());
        }
    }

    private void loadItems() throws IOException {
        items.clear();
        itemsModel.setRowCount(0);
        List<String> lines = Files.readAllLines(Paths.get(ITEMS_FILE));
        for (String l : lines) {
            if (l.trim().isEmpty()) continue;
            String[] p = l.split("\\|", -1);
            if (p.length < 4) continue;
            double price = 0;
            try { price = Double.parseDouble(p[3]); } catch (Exception ex) { price = 0; }
            Item it = new Item(p[0], p[1], p[2], price);
            items.add(it);
            itemsModel.addRow(new Object[]{it.id, it.name, it.group, formatPrice(it.price)});
            int idnum = Integer.parseInt(it.id);
            nextItemId = Math.max(nextItemId, idnum + 1);
        }
    }

    private void loadCustomers() throws IOException {
        customers.clear();
        customersModel.setRowCount(0);
        List<String> lines = Files.readAllLines(Paths.get(CUSTOMERS_FILE));
        for (String l : lines) {
            if (l.trim().isEmpty()) continue;
            String[] p = l.split("\\|", -1);
            if (p.length < 4) continue;
            Customer c = new Customer(p[0], p[1], p[2], p[3]);
            customers.add(c);
            customersModel.addRow(new Object[]{c.id, c.name, c.address, c.phone});
            int idnum = Integer.parseInt(c.id);
            nextCustomerId = Math.max(nextCustomerId, idnum + 1);
        }
    }

    private void loadPurchases() throws IOException {
        purchases.clear();
        purchasesModel.setRowCount(0);
        List<String> lines = Files.readAllLines(Paths.get(PURCHASES_FILE));
        for (String l : lines) {
            if (l.trim().isEmpty()) continue;
            String[] p = l.split("\\|", -1);
            if (p.length < 3) continue;
            int q = 1;
            try { q = Integer.parseInt(p[2]); } catch (Exception ex) { q = 1; }
            PurchaseEntry e = new PurchaseEntry(p[0], p[1], q);
            purchases.add(e);
            addPurchaseToTable(e);
        }
    }

    private void saveItems() throws IOException {
        try (PrintWriter pw = new PrintWriter(ITEMS_FILE)) {
            for (Item it : items) {
                pw.println(it.id + "|" + it.name + "|" + it.group + "|" + it.price);
            }
        }
    }

    private void saveCustomers() throws IOException {
        try (PrintWriter pw = new PrintWriter(CUSTOMERS_FILE)) {
            for (Customer c : customers) {
                pw.println(c.id + "|" + c.name + "|" + c.address + "|" + c.phone);
            }
        }
    }

    private void savePurchases() throws IOException {
        try (PrintWriter pw = new PrintWriter(PURCHASES_FILE)) {
            for (PurchaseEntry e : purchases) {
                pw.println(e.customerId + "|" + e.itemId + "|" + e.quantity);
            }
        }
    }

    // --- GUI building ---
    private void buildUI() {
        JTabbedPane tabs = new JTabbedPane();

        // Items panel
        JPanel itemsPanel = new JPanel(new BorderLayout());
        itemsPanel.add(new JScrollPane(itemsTable), BorderLayout.CENTER);
        itemsPanel.add(buildAddItemPanel(), BorderLayout.SOUTH);
        tabs.add("Mặt hàng", itemsPanel);

        // Customers panel
        JPanel customersPanel = new JPanel(new BorderLayout());
        customersPanel.add(new JScrollPane(customersTable), BorderLayout.CENTER);
        customersPanel.add(buildAddCustomerPanel(), BorderLayout.SOUTH);
        tabs.add("Khách hàng", customersPanel);

        // Purchases panel
        JPanel purchasesPanel = new JPanel(new BorderLayout());
        purchasesPanel.add(new JScrollPane(purchasesTable), BorderLayout.CENTER);
        purchasesPanel.add(buildPurchasesControlPanel(), BorderLayout.SOUTH);
        tabs.add("Danh sách mua hàng", purchasesPanel);

        add(tabs, BorderLayout.CENTER);

        // Menu
        JMenuBar mb = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem saveAll = new JMenuItem("Lưu tất cả");
        saveAll.addActionListener(e -> {
            try { saveItems(); saveCustomers(); savePurchases(); JOptionPane.showMessageDialog(this, "Lưu thành công"); }
            catch(Exception ex){ JOptionPane.showMessageDialog(this, "Lỗi lưu: " + ex.getMessage()); }
        });
        file.add(saveAll);
        mb.add(file);
        setJMenuBar(mb);
    }

    private JPanel buildAddItemPanel() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField nameF = new JTextField(15);
        JComboBox<String> groupC = new JComboBox<>(new String[]{"Hàng thời trang", "Hàng tiêu dùng", "Hàng điện máy", "Hàng gia dụng"});
        JTextField priceF = new JTextField(8);
        JButton addBtn = new JButton("Thêm mặt hàng");

        p.add(new JLabel("Tên:")); p.add(nameF);
        p.add(new JLabel("Nhóm:")); p.add(groupC);
        p.add(new JLabel("Giá:")); p.add(priceF);
        p.add(addBtn);

        addBtn.addActionListener(e -> {
            try {
                String name = nameF.getText().trim();
                String group = (String) groupC.getSelectedItem();
                String priceS = priceF.getText().trim();
                if (name.isEmpty()) throw new IllegalArgumentException("Tên không được để trống");
                if (priceS.isEmpty()) throw new IllegalArgumentException("Giá không được để trống");
                double price = Double.parseDouble(priceS);
                if (price < 0) throw new IllegalArgumentException("Giá phải lớn hơn hoặc bằng 0");
                String id = String.format("%04d", nextItemId++);
                Item it = new Item(id, name, group, price);
                items.add(it);
                itemsModel.addRow(new Object[]{it.id, it.name, it.group, formatPrice(it.price)});
                saveItems();
                JOptionPane.showMessageDialog(this, "Thêm mặt hàng thành công");
                nameF.setText(""); priceF.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Giá nhập sai định dạng");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
            }
        });

        return p;
    }

    private JPanel buildAddCustomerPanel() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField nameF = new JTextField(15);
        JTextField addrF = new JTextField(20);
        JTextField phoneF = new JTextField(10);
        JButton addBtn = new JButton("Thêm khách hàng");

        p.add(new JLabel("Họ tên:")); p.add(nameF);
        p.add(new JLabel("Địa chỉ:")); p.add(addrF);
        p.add(new JLabel("SĐT:")); p.add(phoneF);
        p.add(addBtn);

        addBtn.addActionListener(e -> {
            try {
                String name = nameF.getText().trim();
                String addr = addrF.getText().trim();
                String phone = phoneF.getText().trim();
                if (name.isEmpty()) throw new IllegalArgumentException("Tên không được để trống");
                if (addr.isEmpty()) throw new IllegalArgumentException("Địa chỉ không được để trống");
                if (phone.isEmpty()) throw new IllegalArgumentException("SĐT không được để trống");
                if (!phone.matches("\\d{6,15}")) throw new IllegalArgumentException("SĐT phải là 6-15 chữ số");
                String id = String.format("%05d", nextCustomerId++);
                Customer c = new Customer(id, name, addr, phone);
                customers.add(c);
                customersModel.addRow(new Object[]{c.id, c.name, c.address, c.phone});
                saveCustomers();
                JOptionPane.showMessageDialog(this, "Thêm khách hàng thành công");
                nameF.setText(""); addrF.setText(""); phoneF.setText("");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
            }
        });

        return p;
    }

    private JPanel buildPurchasesControlPanel() {
        JPanel p = new JPanel(new GridLayout(2,1));
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));

        JComboBox<String> customerCB = new JComboBox<>();
        JComboBox<String> itemCB = new JComboBox<>();
        JTextField qtyF = new JTextField(4);
        JButton addPurchaseBtn = new JButton("Thêm mua hàng");
        JButton savePurchaseBtn = new JButton("Lưu QLBH");
        JButton sortByCustomerBtn = new JButton("Sắp xếp theo tên KH");
        JButton sortByItemBtn = new JButton("Sắp xếp theo tên MH");
        JButton invoiceBtn = new JButton("Lập hóa đơn cho KH được chọn");
        JButton removeBtn = new JButton("Xóa mục chọn");

        // fill comboboxes
        refreshComboboxes(customerCB, itemCB);

        top.add(new JLabel("Khách hàng:")); top.add(customerCB);
        top.add(new JLabel("Mặt hàng:")); top.add(itemCB);
        top.add(new JLabel("Số lượng:")); top.add(qtyF);
        top.add(addPurchaseBtn);
        top.add(savePurchaseBtn);
        top.add(removeBtn);

        bottom.add(sortByCustomerBtn); bottom.add(sortByItemBtn); bottom.add(invoiceBtn);

        addPurchaseBtn.addActionListener(e -> {
            try {
                if (customerCB.getItemCount() == 0 || itemCB.getItemCount() == 0) throw new IllegalStateException("Chưa có khách hàng hoặc mặt hàng");
                String cust = (String) customerCB.getSelectedItem();
                String item = (String) itemCB.getSelectedItem();
                String custId = cust.split(" - ")[0];
                String itemId = item.split(" - ")[0];
                String qtys = qtyF.getText().trim();
                if (qtys.isEmpty()) throw new IllegalArgumentException("Số lượng không được để trống");
                int q = Integer.parseInt(qtys);
                if (q <= 0) throw new IllegalArgumentException("Số lượng phải lớn hơn 0");
                // check not more than 10 item types for this customer
                long countTypes = purchases.stream().filter(x -> x.customerId.equals(custId)).map(x->x.itemId).distinct().count();
                boolean exists = purchases.stream().anyMatch(x -> x.customerId.equals(custId) && x.itemId.equals(itemId));
                if (exists) throw new IllegalArgumentException("Khách hàng này đã mua mặt hàng này rồi (không được trùng)");
                if (countTypes >= 10) throw new IllegalArgumentException("Mỗi khách hàng không mua quá 10 loại mặt hàng một lần");
                PurchaseEntry pe = new PurchaseEntry(custId, itemId, q);
                purchases.add(pe);
                addPurchaseToTable(pe);
                qtyF.setText("");
                JOptionPane.showMessageDialog(this, "Thêm mua hàng thành công");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Số lượng phải là số nguyên");
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Lỗi: " + ex.getMessage());
            }
        });

        savePurchaseBtn.addActionListener(e -> {
            try { savePurchases(); JOptionPane.showMessageDialog(this, "Lưu QLBH thành công"); }
            catch(Exception ex){ JOptionPane.showMessageDialog(this, "Lỗi lưu QLBH: " + ex.getMessage()); }
        });

        sortByCustomerBtn.addActionListener(e -> {
            purchases.sort(Comparator.comparing(pe -> getCustomerName(pe.customerId), String.CASE_INSENSITIVE_ORDER));
            refreshPurchasesTable();
        });

        sortByItemBtn.addActionListener(e -> {
            purchases.sort(Comparator.comparing(pe -> getItemName(pe.itemId), String.CASE_INSENSITIVE_ORDER));
            refreshPurchasesTable();
        });

        invoiceBtn.addActionListener(e -> {
            int r = purchasesTable.getSelectedRow();
            if (r < 0) { JOptionPane.showMessageDialog(this, "Chọn 1 mục mua hàng để lập hóa đơn cho khách hàng tương ứng"); return; }
            String custId = (String) purchasesTable.getValueAt(r, 0);
            showInvoiceForCustomer(custId);
        });

        removeBtn.addActionListener(e -> {
            int r = purchasesTable.getSelectedRow();
            if (r < 0) { JOptionPane.showMessageDialog(this, "Chọn 1 mục để xóa"); return; }
            String custId = (String) purchasesTable.getValueAt(r, 0);
            String itemId = (String) purchasesTable.getValueAt(r, 2);
            purchases.removeIf(pe -> pe.customerId.equals(custId) && pe.itemId.equals(itemId));
            refreshPurchasesTable();
            try { savePurchases(); } catch(Exception ex) { /* ignore */ }
        });

        p.add(top); p.add(bottom);
        return p;
    }

    private void addPurchaseToTable(PurchaseEntry e) {
        String custName = getCustomerName(e.customerId);
        String itemName = getItemName(e.itemId);
        purchasesModel.addRow(new Object[]{e.customerId, custName, e.itemId, itemName, e.quantity});
    }

    private void refreshComboboxes(JComboBox<String> customerCB, JComboBox<String> itemCB) {
        customerCB.removeAllItems();
        itemCB.removeAllItems();
        for (Customer c : customers) customerCB.addItem(c.id + " - " + c.name);
        for (Item it : items) itemCB.addItem(it.id + " - " + it.name);
    }

    private void refreshPurchasesTable() {
        purchasesModel.setRowCount(0);
        for (PurchaseEntry e : purchases) addPurchaseToTable(e);
    }

    private String getCustomerName(String id) {
        return customers.stream().filter(c -> c.id.equals(id)).map(c -> c.name).findFirst().orElse("<unknown>");
    }

    private String getItemName(String id) {
        return items.stream().filter(i -> i.id.equals(id)).map(i -> i.name).findFirst().orElse("<unknown>");
    }

    private Item findItem(String id) {
        return items.stream().filter(i -> i.id.equals(id)).findFirst().orElse(null);
    }

    private void showInvoiceForCustomer(String custId) {
        Customer c = customers.stream().filter(x -> x.id.equals(custId)).findFirst().orElse(null);
        if (c == null) { JOptionPane.showMessageDialog(this, "Không tìm thấy khách hàng"); return; }
        // gather purchases
        var list = new List<PurchaseEntry>();
        for (PurchaseEntry p : purchases) if (p.customerId.equals(custId)) list.add(p);
        if (list.isEmpty()) { JOptionPane.showMessageDialog(this, "Khách hàng chưa mua gì"); return; }

        // build invoice text
        StringBuilder sb = new StringBuilder();
        DecimalFormat df = new DecimalFormat("#,###.##");
        sb.append("HÓA ĐƠN BÁN HÀNG\n");
        sb.append("Khách hàng: ").append(c.name).append(" (").append(c.id).append(")\n");
        sb.append("Địa chỉ: ").append(c.address).append("\n");
        sb.append("SĐT: ").append(c.phone).append("\n\n");
        sb.append(String.format("%-6s %-30s %-8s %-10s %-10s\n", "Mã", "Tên", "SL", "Đơn giá", "Thành tiền"));
        double total = 0;
        for (PurchaseEntry p : list) {
            Item it = findItem(p.itemId);
            if (it == null) continue;
            double line = it.price * p.quantity;
            total += line;
            sb.append(String.format("%-6s %-30s %-8d %-10s %-10s\n", it.id, it.name, p.quantity, formatPrice(it.price), formatPrice(line)));
        }
        sb.append("\nTỔNG: ").append(formatPrice(total)).append("\n");

        JTextArea ta = new JTextArea(sb.toString());
        ta.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        ta.setEditable(false);
        JOptionPane.showMessageDialog(this, new JScrollPane(ta), "Hóa đơn - " + c.name, JOptionPane.INFORMATION_MESSAGE);
    }

    private String formatPrice(double p) {
        DecimalFormat df = new DecimalFormat("#,###.##");
        return df.format(p);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            SupermarketManager app = new SupermarketManager();
            app.setVisible(true);
        });
    }
}
