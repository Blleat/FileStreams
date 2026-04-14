public class Product {
    private String id;
    private String name;
    private String description;
    private double cost;

    // Assignment specific lengths
    public static final int ID_LENGTH = 6;
    public static final int NAME_LENGTH = 35;
    public static final int DESC_LENGTH = 75;

    public Product(String id, String name, String description, double cost) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.cost = cost;
    }

    // Utility function to pad or truncate strings to a fixed length
    private String padString(String text, int length) {
        if (text == null) text = "";
        if (text.length() > length) {
            return text.substring(0, length);
        }
        return String.format("%-" + length + "s", text);
    }

    // Getters that return formatted strings ready for RandomAccessFile
    public String getFormattedId() { return padString(id, ID_LENGTH); }
    public String getFormattedName() { return padString(name, NAME_LENGTH); }
    public String getFormattedDescription() { return padString(description, DESC_LENGTH); }
    public double getCost() { return cost; }

    // Normal getters for display
    public String getId() { return id.trim(); }
    public String getName() { return name.trim(); }
    public String getDescription() { return description.trim(); }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Desc: %s | Cost: $%.2f",
                getId(), getName(), getDescription(), getCost());
    }
}