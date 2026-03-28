package trading;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private double cash;
    private List<Holding> portfolio;
    private List<Transaction> transactions;

    public User(String name, double initialCash) {
        this.name = name;
        this.cash = initialCash;
        this.portfolio = new ArrayList<>();
        this.transactions = new ArrayList<>();
    }

    public boolean buy(Stock stock, int shares) {
        double totalCost = stock.getCurrentPrice() * shares;
        if (cash >= totalCost) {
            cash -= totalCost;
            Holding existing = getHolding(stock);
            if (existing != null) {
                existing.addShares(shares);
            } else {
                portfolio.add(new Holding(stock, shares));
            }
            transactions.add(new Transaction("BUY", stock, shares, stock.getCurrentPrice()));
            return true;
        }
        return false;
    }

    public boolean sell(Stock stock, int shares) {
        Holding holding = getHolding(stock);
        if (holding != null && holding.getShares() >= shares) {
            double totalRevenue = stock.getCurrentPrice() * shares;
            cash += totalRevenue;
            holding.removeShares(shares);
            if (holding.getShares() == 0) {
                portfolio.remove(holding);
            }
            transactions.add(new Transaction("SELL", stock, shares, stock.getCurrentPrice()));
            return true;
        }
        return false;
    }

    private Holding getHolding(Stock stock) {
        for (Holding h : portfolio) {
            if (h.getStock() == stock) {
                return h;
            }
        }
        return null;
    }

    public double getPortfolioValue() {
        double value = cash;
        for (Holding h : portfolio) {
            value += h.getStock().getCurrentPrice() * h.getShares();
        }
        return value;
    }

    public void savePortfolio(java.io.PrintWriter writer) {
        writer.println(name + "," + cash);
        for (Holding h : portfolio) {
            writer.println(h.getStock().getSymbol() + "," + h.getShares() + "," + h.getBuyPrice());
        }
        writer.println("END_PORTFOLIO");
    }

    public void loadPortfolio(java.util.Scanner scanner, java.util.List<Stock> stocks) {
        name = scanner.next();
        cash = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.equals("END_PORTFOLIO")) break;
            String[] parts = line.split(",");
            String symbol = parts[0];
            int shares = Integer.parseInt(parts[1]);
            double buyPrice = Double.parseDouble(parts[2]);
            Stock stock = findStock(stocks, symbol);
            if (stock != null) {
                portfolio.add(new Holding(stock, shares, buyPrice));
            }
        }
    }

    private Stock findStock(List<Stock> stocks, String symbol) {
        for (Stock s : stocks) {
            if (s.getSymbol().equals(symbol)) return s;
        }
        return null;
    }

    // Getters
    public String getName() { return name; }
    public double getCash() { return cash; }
    public List<Holding> getPortfolio() { return new ArrayList<>(portfolio); }
    public List<Transaction> getTransactions() { return new ArrayList<>(transactions); }
}
