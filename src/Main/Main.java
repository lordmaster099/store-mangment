package Main;

import DAO.*;
import Entity.Client;
import Entity.Product;
import Entity.Receipt;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main extends JFrame {

    private ProductDAO productDAO;
    private ClientDAO clientDAO;
    private ReceiptDAO receiptDAO;

    public Main() {
        // Initialize DAOs
        try {
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mystour", "root", "");
            productDAO = new ProductDAOImpl(connection);
            clientDAO = new ClientDAOImpl(connection);
            receiptDAO = new ReceiptDAOImpl(connection);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database connection failed: " + e.getMessage());
            System.exit(1);
        }

        setTitle("Mystour Management System");
        setSize(700, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel(new GridLayout(8, 1, 10, 10));

        // Create buttons
        JButton testConnectionButton = new JButton("Test Connection");
        JButton addProductButton = new JButton("Add Product");
        JButton modifyProductButton = new JButton("Modify Product");
        JButton deleteProductButton = new JButton("Delete Product");
        JButton listProductsButton = new JButton("List Products");
        JButton addClientButton = new JButton("Add Client");
        JButton findClientButton = new JButton("Find Client");
        JButton modifyClientButton = new JButton("Modify Client");
        JButton deleteClientButton = new JButton("Delete Client");
        JButton listClientsButton = new JButton("List Clients");
        JButton createReceiptButton = new JButton("Create Receipt");
        JButton listReceiptsButton = new JButton("List Receipts");

        // Style buttons
        Insets padding = new Insets(10, 10, 10, 10);
        for (JButton button : new JButton[] { testConnectionButton, addProductButton, modifyProductButton,
                deleteProductButton, listProductsButton,
                addClientButton, findClientButton, modifyClientButton, deleteClientButton, listClientsButton,
                createReceiptButton, listReceiptsButton }) {
            button.setMargin(padding);
            button.setFont(new Font("Arial", Font.PLAIN, 14));
            buttonPanel.add(button);
        }

        // Add actions
        testConnectionButton.addActionListener(e -> testConnection());
        addProductButton.addActionListener(e -> addProduct());
        listProductsButton.addActionListener(e -> listProducts());
        addClientButton.addActionListener(e -> addClient());
        findClientButton.addActionListener(e -> findClient());
        listClientsButton.addActionListener(e -> listClients());
        createReceiptButton.addActionListener(e -> createReceipt());
        listReceiptsButton.addActionListener(e -> listReceipts());
        modifyProductButton.addActionListener(e -> modifyProduct());
        deleteProductButton.addActionListener(e -> deleteProduct());
        modifyClientButton.addActionListener(e -> modifyClient());
        deleteClientButton.addActionListener(e -> deleteClient());

        // Add padding around button panel
        JPanel outerPanel = new JPanel(new BorderLayout());
        outerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        outerPanel.add(buttonPanel, BorderLayout.CENTER);

        add(outerPanel, BorderLayout.CENTER);
    }

    private void testConnection() {
        try {
            if (productDAO.getAllProducts() != null) {
                JOptionPane.showMessageDialog(this, "Connection successful!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Connection failed: " + e.getMessage());
        }
    }

    private void addProduct() {
        JTextField nameField = new JTextField();
        JTextField descField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField stockField = new JTextField();

        Object[] fields = {
                "Name:", nameField,
                "Description:", descField,
                "Price:", priceField,
                "Stock:", stockField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Add Product", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Product product = new Product(
                        Integer.parseInt("0"), // ID is auto-generated
                        nameField.getText(),
                        descField.getText(),
                        Double.parseDouble(priceField.getText()),
                        Integer.parseInt(stockField.getText()));
                productDAO.addProduct(product);
                JOptionPane.showMessageDialog(this, "Product added successfully!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
        }
    }

    private void modifyProduct() {
        List<Product> products = productDAO.getAllProducts();
        DefaultComboBoxModel<Product> model = new DefaultComboBoxModel<>();
        products.forEach(model::addElement);

        JComboBox<Product> productCombo = new JComboBox<>(model);
        productCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
                    boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Product) {
                    Product p = (Product) value;
                    setText(p.getId() + " - " + p.getName() + " (" + p.getStock() + " in stock)");
                }
                return this;
            }
        });

        JTextField nameField = new JTextField();
        JTextField descField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField stockField = new JTextField();

        Object[] fields = {
                "Select Product to Modify:", productCombo,
                "New Name:", nameField,
                "New Description:", descField,
                "New Price:", priceField,
                "New Stock:", stockField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Modify Product", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            Product selected = (Product) productCombo.getSelectedItem();
            selected.setName(nameField.getText());
            selected.setDescription(descField.getText());
            selected.setPrice(Double.parseDouble(priceField.getText()));
            selected.setStock(Integer.parseInt(stockField.getText()));

            productDAO.updateProduct(selected);
            JOptionPane.showMessageDialog(this, "Product updated successfully!");
        }
    }

    private void deleteProduct() {
        List<Product> products = productDAO.getAllProducts();
        DefaultComboBoxModel<Product> model = new DefaultComboBoxModel<>();
        products.forEach(model::addElement);

        JComboBox<Product> productCombo = new JComboBox<>(model);
        productCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
                    boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Product) {
                    Product p = (Product) value;
                    setText(p.getId() + " - " + p.getName());
                }
                return this;
            }
        });

        int confirm = JOptionPane.showConfirmDialog(this,
                new Object[] { "Select Product to Delete:", productCombo },
                "Delete Product",
                JOptionPane.OK_CANCEL_OPTION);

        if (confirm == JOptionPane.OK_OPTION) {
            Product selected = (Product) productCombo.getSelectedItem();
            productDAO.deleteProduct(selected.getId());
            JOptionPane.showMessageDialog(this, "Product deleted successfully!");
        }
    }

    private void listProducts() {
        List<Product> products = productDAO.getAllProducts();
        String[] columnNames = { "ID", "Name", "Price", "Stock" };
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        for (Product p : products) {
            model.addRow(new Object[] { p.getId(), p.getName(), p.getPrice(), p.getStock() });
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);

        JFrame tableFrame = new JFrame("Product List");
        tableFrame.setSize(600, 400);
        tableFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        tableFrame.add(scrollPane);
        tableFrame.setLocationRelativeTo(this);
        tableFrame.setVisible(true);
    }

    private void addClient() {
        JTextField cinField = new JTextField();
        JTextField firstNameField = new JTextField();
        JTextField lastNameField = new JTextField();
        JTextField phoneField = new JTextField();
        JLabel dateLabel = new JLabel("Join Date: " + LocalDate.now()); // Auto-display today's date

        Object[] fields = {
                "CIN:", cinField,
                "First Name:", firstNameField,
                "Last Name:", lastNameField,
                "Phone:", phoneField,
                dateLabel // Show instead of an editable field
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Add Client", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Client client = new Client(
                        Integer.parseInt(cinField.getText()),
                        firstNameField.getText(),
                        lastNameField.getText(),
                        Integer.parseInt(phoneField.getText()),
                        LocalDate.now() // Automatically use today's date
                );
                clientDAO.addClient(client);
                JOptionPane.showMessageDialog(this, "Client added successfully!");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
        }
    }

    private void modifyClient() {
        List<Client> clients = clientDAO.getAllClients();
        DefaultComboBoxModel<Client> model = new DefaultComboBoxModel<>();
        clients.forEach(model::addElement);

        JComboBox<Client> clientCombo = new JComboBox<>(model);
        clientCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
                    boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Client) {
                    Client c = (Client) value;
                    setText(c.getCin() + " - " + c.getFirstName() + " " + c.getLastName());
                }
                return this;
            }
        });

        JTextField firstNameField = new JTextField();
        JTextField lastNameField = new JTextField();
        JTextField phoneField = new JTextField();

        Object[] fields = {
                "Select Client to Modify:", clientCombo,
                "New First Name:", firstNameField,
                "New Last Name:", lastNameField,
                "New Phone:", phoneField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Modify Client", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            Client selected = (Client) clientCombo.getSelectedItem();
            selected.setFirstName(firstNameField.getText());
            selected.setLastName(lastNameField.getText());
            selected.setPhoneNumber(Integer.parseInt(phoneField.getText()));

            clientDAO.updateClient(selected);
            JOptionPane.showMessageDialog(this, "Client updated successfully!");
        }
    }

    private void deleteClient() {
        List<Client> clients = clientDAO.getAllClients();
        DefaultComboBoxModel<Client> model = new DefaultComboBoxModel<>();
        clients.forEach(model::addElement);

        JComboBox<Client> clientCombo = new JComboBox<>(model);
        clientCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
                    boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Client) {
                    Client c = (Client) value;
                    setText(c.getCin() + " - " + c.getFirstName() + " " + c.getLastName());
                }
                return this;
            }
        });

        int confirm = JOptionPane.showConfirmDialog(this,
                new Object[] { "Select Client to Delete:", clientCombo },
                "Delete Client",
                JOptionPane.OK_CANCEL_OPTION);

        if (confirm == JOptionPane.OK_OPTION) {
            Client selected = (Client) clientCombo.getSelectedItem();
            clientDAO.deleteClient(selected.getCin());
            JOptionPane.showMessageDialog(this, "Client deleted successfully!");
        }
    }

    private void findClient() {
        String input = JOptionPane.showInputDialog(this, "Enter Client CIN:");
        if (input == null || input.trim().isEmpty())
            return;

        try {
            int cin = Integer.parseInt(input);
            Client client = clientDAO.getClientByCIN(cin);
            if (client != null) {
                JOptionPane.showMessageDialog(this,
                        "Client Found:\n" +
                                "Name: " + client.getFirstName() + " " + client.getLastName() + "\n" +
                                "Phone: " + client.getPhoneNumber() + "\n" +
                                "Join Date: " + client.getJoinDate());
            } else {
                JOptionPane.showMessageDialog(this, "Client not found");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void listClients() {
        List<Client> clients = clientDAO.getAllClients();
        String[] columnNames = { "CIN", "First Name", "Last Name", "Join Date" };
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        for (Client c : clients) {
            model.addRow(new Object[] { c.getCin(), c.getFirstName(), c.getLastName(), c.getJoinDate() });
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);

        JFrame tableFrame = new JFrame("Client List");
        tableFrame.setSize(600, 400);
        tableFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        tableFrame.add(scrollPane);
        tableFrame.setLocationRelativeTo(this);
        tableFrame.setVisible(true);
    }

    private void createReceipt() {
        // Get all clients and products
        List<Client> clients = clientDAO.getAllClients();
        List<Product> products = productDAO.getAllProducts();

        // Create dropdown models
        DefaultComboBoxModel<Client> clientModel = new DefaultComboBoxModel<>();
        DefaultComboBoxModel<Product> productModel = new DefaultComboBoxModel<>();

        // Populate dropdowns
        clients.forEach(clientModel::addElement);
        products.forEach(productModel::addElement);

        // Create UI components
        JComboBox<Client> clientCombo = new JComboBox<>(clientModel);
        JComboBox<Product> productCombo = new JComboBox<>(productModel);
        JTextField amountField = new JTextField();

        // Custom renderers to show meaningful text
        clientCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
                    boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Client) {
                    Client c = (Client) value;
                    setText(c.getCin() + " - " + c.getFirstName() + " " + c.getLastName());
                }
                return this;
            }
        });

        productCombo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
                    boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Product) {
                    Product p = (Product) value;
                    setText(p.getId() + " - " + p.getName() + " (" + p.getPrice() + " DT)");
                }
                return this;
            }
        });

        Object[] fields = {
                "Client:", clientCombo,
                "Product:", productCombo,
                "Amount:", amountField
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Create New Receipt", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                Client selectedClient = (Client) clientCombo.getSelectedItem();
                Product selectedProduct = (Product) productCombo.getSelectedItem();
                int amount = Integer.parseInt(amountField.getText());

                // Generate receipt ID (you might want a better ID generation system)
                int receiptId = receiptDAO.getAllReceipts().size() + 1;

                Receipt receipt = new Receipt(
                        receiptId,
                        selectedClient.getCin(),
                        selectedProduct.getId(),
                        LocalDateTime.now(),
                        amount);

                receiptDAO.addReceipt(receipt);
                JOptionPane.showMessageDialog(this, "Receipt created successfully!");

                // Update product stock
                selectedProduct.setStock(selectedProduct.getStock() - amount);
                productDAO.updateProduct(selectedProduct);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            }
        }
    }

    private void listReceipts() {
        List<Receipt> receipts = receiptDAO.getAllReceipts();
        String[] columnNames = { "ID", "Client CIN", "Product ID", "Date", "Amount" };
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        for (Receipt r : receipts) {
            model.addRow(new Object[] { r.getId(), r.getClientCIN(), r.getProductId(), r.getDate(), r.getAmount() });
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        table.setFillsViewportHeight(true);

        JFrame tableFrame = new JFrame("Receipt List");
        tableFrame.setSize(800, 400);
        tableFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        tableFrame.add(scrollPane);
        tableFrame.setLocationRelativeTo(this);
        tableFrame.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new Main().setVisible(true);
        });
    }
}