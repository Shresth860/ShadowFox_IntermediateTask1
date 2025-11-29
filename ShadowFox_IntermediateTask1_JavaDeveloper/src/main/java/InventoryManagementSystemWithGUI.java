import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

// -------- Model Class --------
class Item {
    String id;
    String name;
    int quantity;
    double price;

    Item(String id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }
}

// -------- GUI + Logic --------
public class InventoryManagementSystemWithGUI extends JFrame {

    private ArrayList<Item> inventory = new ArrayList<>();
    private DefaultTableModel tableModel;

    private JTextField idField, nameField, qtyField, priceField;

    public InventoryManagementSystemWithGUI() {
        setTitle("Inventory Management System");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        // -------- TOP PANEL (Form) --------
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        formPanel.add(new JLabel("Product ID:"));
        idField = new JTextField();
        formPanel.add(idField);

        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Quantity:"));
        qtyField = new JTextField();
        formPanel.add(qtyField);

        formPanel.add(new JLabel("Price:"));
        priceField = new JTextField();
        formPanel.add(priceField);

        add(formPanel, BorderLayout.NORTH);

        // -------- CENTER PANEL (Table) --------
        String[] columns = {"ID", "Name", "Quantity", "Price"};
        tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // -------- BOTTOM PANEL (Buttons) --------
        JPanel buttonPanel = new JPanel();

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update Quantity");
        JButton deleteBtn = new JButton("Delete");
        JButton refreshBtn = new JButton("Refresh");

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(refreshBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // -------- BUTTON ACTIONS --------

        addBtn.addActionListener(e -> addItem());

        updateBtn.addActionListener(e -> updateQuantity());

        deleteBtn.addActionListener(e -> deleteItem());

        refreshBtn.addActionListener(e -> refreshTable());
    }

    // -------- Logic Methods --------

    private void addItem() {
        try {
            String id = idField.getText();
            String name = nameField.getText();
            int qty = Integer.parseInt(qtyField.getText());
            double price = Double.parseDouble(priceField.getText());

            inventory.add(new Item(id, name, qty, price));
            JOptionPane.showMessageDialog(this, "Item Added!");
            refreshTable();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void updateQuantity() {
        String id = idField.getText();
        int newQty = Integer.parseInt(qtyField.getText());

        for (Item item : inventory) {
            if (item.id.equals(id)) {
                item.quantity = newQty;
                JOptionPane.showMessageDialog(this, "Quantity Updated!");
                refreshTable();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Item not found!");
    }

    private void deleteItem() {
        String id = idField.getText();

        inventory.removeIf(item -> item.id.equals(id));
        JOptionPane.showMessageDialog(this, "Item Deleted!");
        refreshTable();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);

        for (Item item : inventory) {
            tableModel.addRow(new Object[]{
                    item.id, item.name, item.quantity, item.price
            });
        }
    }

    // -------- MAIN --------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new InventoryManagementSystemWithGUI().setVisible(true);
        });
    }
}
