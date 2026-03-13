public class Invoice {

    private String partNumber;
    private String partDescription;
    private int quantity;
    private double price;

    public Invoice(String partNumber, String partDescription, int quantity, double price) {
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        setQuantity(quantity);
        setPrice(price);
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }

    public double getInvoiceAmount() {
        return quantity * price;
    }

    public String toString() {
        return "Part: " + partNumber +
               ", Description: " + partDescription +
               ", Quantity: " + quantity +
               ", Price: " + price +
               ", Total: " + getInvoiceAmount();
    }
}