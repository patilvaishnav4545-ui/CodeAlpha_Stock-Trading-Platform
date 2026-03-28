package trading;

public class Holding {
    private Stock stock;
    private int shares;
    private double buyPrice;

    public Holding(Stock stock, int shares) {
        this.stock = stock;
        this.shares = shares;
        this.buyPrice = stock.getCurrentPrice();
    }

    public Holding(Stock stock, int shares, double buyPrice) {
        this.stock = stock;
        this.shares = shares;
        this.buyPrice = buyPrice;
    }

    public void addShares(int additional) {
        this.shares += additional;
    }

    public void removeShares(int reduce) {
        this.shares -= reduce;
    }

    public double getCurrentValue() {
        return stock.getCurrentPrice() * shares;
    }

    public double getProfitLoss() {
        return (stock.getCurrentPrice() - buyPrice) * shares;
    }

    // Getters
    public Stock getStock() { return stock; }
    public int getShares() { return shares; }
    public double getBuyPrice() { return buyPrice; }
}
