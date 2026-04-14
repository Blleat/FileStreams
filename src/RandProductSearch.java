import javax.swing.*;
import java.awt.*;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

public class RandProductSearch extends JFrame {
    private JTextField searchField;
    private JTextArea resultArea;
    private final String FILE_NAME = "products_random.dat";

    public RandProductSearch() {
        setTitle("Random Product Search");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Search partial name:"));
        searchField = new JTextField(15);
        JButton searchButton = new JButton("Search");
        JButton quitButton = new JButton("Quit");

        topPanel.add(searchField);
        topPanel.add(searchButton);
        topPanel.add(quitButton);
        add(topPanel, BorderLayout.NORTH);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        searchButton.addActionListener(e -> searchRecords());
        quitButton.addActionListener(e -> System.exit(0));
    }

    private void searchRecords() {
        String searchTerm = searchField.getText().trim().toLowerCase();
        resultArea.setText(""); // Clear previous results

        if (searchTerm.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter a search term.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (RandomAccessFile raf = new RandomAccessFile(FILE_NAME, "r")) {
            raf.seek(0);
            boolean found = false;

            while (true) {
                try {
                    String name = readString(raf, Product.NAME_LENGTH);
                    String desc = readString(raf, Product.DESC_LENGTH);
                    String id = readString(raf, Product.ID_LENGTH);
                    double cost = raf.readDouble();

                    if (name.toLowerCase().contains(searchTerm)) {
                        resultArea.append(String.format("ID: %s | Name: %s\nDesc: %s | Cost: $%.2f\n\n",
                                id, name, desc, cost));
                        found = true;
                    }
                } catch (EOFException e) {
                    break; // Reached end of file
                }
            }

            if (!found) {
                resultArea.append("No products found matching: " + searchTerm);
            }

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error reading file. Has any data been created?", "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Helper method to read a fixed length of characters from the binary file
    private String readString(RandomAccessFile file, int length) throws IOException {
        char[] chars = new char[length];
        for (int i = 0; i < length; i++) {
            chars[i] = file.readChar();
        }
        return new String(chars).trim();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RandProductSearch().setVisible(true));
    }
}
