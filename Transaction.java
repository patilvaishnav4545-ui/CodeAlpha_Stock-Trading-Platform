package trading;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private String type;
    private Stock stock;
    private int shares;
    private double price;
    private String timestamp;

    public Transaction(String type, Stock stock, int shares, double price) {
        this.type = type;
        this.stock = stock;
        this.shares = shares;
        this.price = price;
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    @Override
    public String toString() {
        return String.format("[%s] %s %d shares of %s at $%.2f", timestamp, type, shares, stock.getSymbol(), price);
    }

    // Getters
    public String getType() { return type; }
    public Stock getStock() { return stock; }
    public int getShares() { return shares; }
    public double getPrice() { return price; }
    public String getTimestamp() { return timestamp; }
}
