package trading;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.io.*;

public class StockTradingPlatform {
    private static List<Stock> market;
    private static User user;
    private static Scanner scanner = new Scanner(System.in);
    private static Random rand = new Random();

    public static void main(String[] args) {
        initializeMarket();
        loadPortfolio();
        boolean running = true;
        while (running) {
            updateMarketPrices();
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();
            handleChoice(choice);
            if (choice == 0) running = false;
        }
        savePortfolio();
        System.out.println("Goodbye!");
    }

    private static void initializeMarket() {
        market = new ArrayList<>();
        market.add(new Stock("Apple Inc.", "AAPL", 150.0));
        market.add(new Stock("Google LLC", "GOOGL", 2800.0));
        market.add(new Stock("Microsoft", "MSFT", 300.0));
        market.add(new Stock("Tesla", "TSLA", 700.0));
        market.add(new Stock("Amazon", "AMZN", 3400.0));
        user = new User("Trader", 10000.0); // $10k initial cash
    }

    private static void updateMarketPrices() {
        for (Stock stock : market) {
            stock.updatePrice();
        }
    }

    private static void showMenu() {
        System.out.println("\n=== Stock Trading Platform ===");
        System.out.printf("Cash: $%.2f | Portfolio Value: $%.2f%n", user.getCash(), user.getPortfolioValue());
        System.out.println("1. View Market Data");
        System.out.println("2. View Portfolio");
        System.out.println("3. Buy Shares");
        System.out.println("4. Sell Shares");
        System.out.println("5. View Transactions");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    private static void handleChoice(int choice) {
        switch (choice) {
            case 1:
                viewMarket();
                break;
            case 2:
                viewPortfolio();
                break;
            case 3:
                buyShares();
                break;
            case 4:
                sellShares();
                break;
            case 5:
                viewTransactions();
                break;
            case 0:
                System.out.println("Exiting...");
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    private static void viewMarket() {
        System.out.println("\nMarket Data:");
        System.out.println("Symbol | Name | Price | Change");
        for (Stock stock : market) {
            List<Double> history = stock.getPriceHistory();
            double change = history.get(history.size() - 1) - history.get(history.size() - 2);
            System.out.printf("%s | %s | $%.2f | %.2f%n", stock.getSymbol(), stock.getName(), stock.getCurrentPrice(), change);
        }
    }

    private static void viewPortfolio() {
        System.out.println("\nPortfolio:");
        double totalValue = user.getCash();
        double totalPL = 0.0;
        for (Holding h : user.getPortfolio()) {
            double value = h.getCurrentValue();
            double pl = h.getProfitLoss();
            totalValue += value;
            totalPL += pl;
            System.out.printf("%s: %d shares @ $%.2f | Current $%.2f | P/L $%.2f%n",
                h.getStock().getSymbol(), h.getShares(), h.getBuyPrice(), h.getStock().getCurrentPrice(), pl);
        }
        System.out.printf("Total Portfolio Value: $%.2f | Total P/L: $%.2f%n", totalValue, totalPL);
    }

    private static void buyShares() {
        System.out.print("Enter stock symbol: ");
        String symbol = scanner.nextLine().toUpperCase();
        Stock stock = findStock(symbol);
        if (stock == null) {
            System.out.println("Stock not found!");
            return;
        }
        System.out.print("Enter number of shares: ");
        int shares = scanner.nextInt();
        if (user.buy(stock, shares)) {
            System.out.println("Purchase successful!");
        } else {
            System.out.println("Insufficient cash!");
        }
    }

    private static void sellShares() {
        System.out.print("Enter stock symbol: ");
        String symbol = scanner.nextLine().toUpperCase();
        Stock stock = findStock(symbol);
        if (stock == null) {
            System.out.println("Stock not found!");
            return;
        }
        System.out.print("Enter number of shares: ");
        int shares = scanner.nextInt();
        if (user.sell(stock, shares)) {
            System.out.println("Sale successful!");
        } else {
            System.out.println("Insufficient shares!");
        }
    }

    private static void viewTransactions() {
        System.out.println("\nRecent Transactions:");
        for (Transaction t : user.getTransactions()) {
            System.out.println(t);
        }
    }

    private static Stock findStock(String symbol) {
        for (Stock s : market) {
            if (s.getSymbol().equals(symbol)) {
                return s;
            }
        }
        return null;
    }

    private static void savePortfolio() {
        try (PrintWriter writer = new PrintWriter("portfolio.txt")) {
            user.savePortfolio(writer);
            System.out.println("Portfolio saved.");
        } catch (IOException e) {
            System.out.println("Error saving portfolio: " + e.getMessage());
        }
    }

    private static void loadPortfolio() {
        File file = new File("portfolio.txt");
        if (file.exists()) {
            try (Scanner fileScanner = new Scanner(file)) {
                user.loadPortfolio(fileScanner, market);
                System.out.println("Portfolio loaded.");
            } catch (FileNotFoundException e) {
                System.out.println("No portfolio file found.");
            }
        }
    }
}
