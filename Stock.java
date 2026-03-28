package trading;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Stock {
    private String name;
    private String symbol;
    private double currentPrice;
    private List<Double> priceHistory;

    public Stock(String name, String symbol, double initialPrice) {
        this.name = name;
        this.symbol = symbol;
        this.currentPrice = initialPrice;
        this.priceHistory = new ArrayList<>();
        this.priceHistory.add(initialPrice);
    }

    public void updatePrice() {
        Random rand = new Random();
        double change = (rand.nextDouble() - 0.5) * 0.1; // +/- 5% change
        this.currentPrice *= (1 + change);
        this.currentPrice = Math.max(0.01, this.currentPrice); // Min price 0.01
        this.priceHistory.add(this.currentPrice);
    }

    // Getters
    public String getName() { return name; }
    public String getSymbol() { return symbol; }
    public double getCurrentPrice() { return currentPrice; }
    public List<Double> getPriceHistory() { return new ArrayList<>(priceHistory); }
}
