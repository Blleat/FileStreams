import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.io.RandomAccessFile;

public class RandProductMaker extends JFrame {
    private JTextField nameField, descField, idField, costField, countField;
    private int recordCount = 0;
    private final String FILE_NAME = "products_random.dat";

    public RandProductMaker() {
        setTitle("Random Product Maker");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("Product Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Description:"));
        descField = new JTextField();
        inputPanel.add(descField);

        inputPanel.add(new JLabel("ID (6 chars):"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Cost:"));
        costField = new JTextField();
        inputPanel.add(costField);

        inputPanel.add(new JLabel("Record Count:"));
        countField = new JTextField("0");
        countField.setEditable(false);
        countField.setBackground(Color.LIGHT_GRAY);
        inputPanel.add(countField);

        add(inputPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton addButton = new JButton("Add Record");
        JButton quitButton = new JButton("Quit");

        addButton.addActionListener(e -> addRecord());
        quitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(addButton);
        buttonPanel.add(quitButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void addRecord() {
        String name = nameField.getText().trim();
        String desc = descField.getText().trim();
        String id = idField.getText().trim();
        String costStr = costField.getText().trim();

        if (name.isEmpty() || desc.isEmpty() || id.isEmpty() || costStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields must be filled.", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            double cost = Double.parseDouble(costStr);
            Product product = new Product(id, name, desc, cost);

            // Write to RandomAccessFile
            try (RandomAccessFile raf = new RandomAccessFile(FILE_NAME, "rw")) {
                raf.seek(raf.length()); // Move to the end of the file to append
                raf.writeChars(product.getFormattedName());
                raf.writeChars(product.getFormattedDescription());
                raf.writeChars(product.getFormattedId());
                raf.writeDouble(product.getCost());

                recordCount++;
                countField.setText(String.valueOf(recordCount));
                clearFields();
                JOptionPane.showMessageDialog(this, "Record added successfully!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "File error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Cost must be a valid number.", "Validation Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        nameField.setText("");
        descField.setText("");
        idField.setText("");
        costField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RandProductMaker().setVisible(true));
    }
}