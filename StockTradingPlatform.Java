import java.io.*;
import java.util.*;

class Stock {
    private String symbol;
    private String companyName;
    private double price;

    public Stock(String symbol, String companyName, double price) {
        this.symbol = symbol;
        this.companyName = companyName;
        this.price = price;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

class Holding {
    private String symbol;
    private int quantity;
    private double averagePrice;

    public Holding(String symbol, int quantity, double averagePrice) {
        this.symbol = symbol;
        this.quantity = quantity;
        this.averagePrice = averagePrice;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getAveragePrice() {
        return averagePrice;
    }

    public void addShares(int quantity, double price) {
        double totalCost =
                (this.quantity * this.averagePrice) +
                (quantity * price);

        this.quantity += quantity;
        this.averagePrice = totalCost / this.quantity;
    }

    public void removeShares(int quantity) {
        this.quantity -= quantity;
    }
}

public class StockTradingPlatform {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Stock> stocks = new ArrayList<>();
    static ArrayList<Holding> portfolio = new ArrayList<>();
    static ArrayList<String> transactions = new ArrayList<>();

    static double balance = 100000.00;

    public static void main(String[] args) {

        loadTransactions();

        addStocks();

        int choice;

        System.out.println("======================================");
        System.out.println("       STOCK TRADING PLATFORM");
        System.out.println("======================================");

        do {
            displayMenu();

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayStocks();
                    break;

                case 2:
                    buyStock();
                    break;

                case 3:
                    sellStock();
                    break;

                case 4:
                    displayPortfolio();
                    break;

                case 5:
                    displayBalance();
                    break;

                case 6:
                    displayTransactions();
                    break;

                case 7:
                    updateStockPrice();
                    break;

                case 8:
                    System.out.println("\nThank you for using Stock Trading Platform!");
                    saveTransactions();
                    break;

                default:
                    System.out.println("\nInvalid choice. Please try again.");
            }

        } while (choice != 8);

        sc.close();
    }


    static void addStocks() {

        stocks.add(new Stock("AAPL", "Apple", 225.00));
        stocks.add(new Stock("GOOG", "Google", 195.00));
        stocks.add(new Stock("MSFT", "Microsoft", 420.00));
        stocks.add(new Stock("AMZN", "Amazon", 190.00));
        stocks.add(new Stock("TSLA", "Tesla", 250.00));
    }

    static void displayMenu() {

        System.out.println("\n--------------------------------------");
        System.out.println("              MAIN MENU");
        System.out.println("--------------------------------------");
        System.out.println("1. View Available Stocks");
        System.out.println("2. Buy Stock");
        System.out.println("3. Sell Stock");
        System.out.println("4. View Portfolio");
        System.out.println("5. Check Balance");
        System.out.println("6. Transaction History");
        System.out.println("7. Update Stock Price");
        System.out.println("8. Exit");
        System.out.println("--------------------------------------");
    }

    
    static void displayStocks() {

        System.out.println("\n========== AVAILABLE STOCKS ==========");

        System.out.printf("%-10s %-15s %-10s%n",
                "Symbol", "Company", "Price");

        System.out.println("--------------------------------------");

        for (Stock stock : stocks) {

            System.out.printf("%-10s %-15s ₹%.2f%n",
                    stock.getSymbol(),
                    stock.getCompanyName(),
                    stock.getPrice());
        }
    }

    
    static Stock findStock(String symbol) {

        for (Stock stock : stocks) {

            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }

        return null;
    }

    
    static Holding findHolding(String symbol) {

        for (Holding holding : portfolio) {

            if (holding.getSymbol().equalsIgnoreCase(symbol)) {
                return holding;
            }
        }

        return null;
    }


    static void buyStock() {

        displayStocks();

        System.out.print("\nEnter stock symbol: ");
        String symbol = sc.next();

        Stock stock = findStock(symbol);

        if (stock == null) {

            System.out.println("Stock not found.");
            return;
        }

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        if (quantity <= 0) {

            System.out.println("Quantity must be greater than 0.");
            return;
        }

        double totalCost = stock.getPrice() * quantity;

        if (totalCost > balance) {

            System.out.println("Insufficient balance.");
            return;
        }

        balance -= totalCost;

        Holding holding = findHolding(symbol);

        if (holding == null) {

            holding = new Holding(
                    stock.getSymbol(),
                    quantity,
                    stock.getPrice()
            );

            portfolio.add(holding);

        } else {

            holding.addShares(quantity, stock.getPrice());
        }

        String transaction =
                "BOUGHT " + quantity + " shares of "
                + stock.getSymbol()
                + " at ₹" + stock.getPrice();

        transactions.add(transaction);

        System.out.println("\nStock purchased successfully!");
        System.out.println("Total Cost: ₹" + totalCost);
        System.out.println("Remaining Balance: ₹" + balance);
    }

    
    static void sellStock() {

        if (portfolio.isEmpty()) {

            System.out.println("\nYou don't own any stocks.");
            return;
        }

        displayPortfolio();

        System.out.print("\nEnter stock symbol: ");
        String symbol = sc.next();

        Holding holding = findHolding(symbol);

        if (holding == null) {

            System.out.println("You don't own this stock.");
            return;
        }

        System.out.print("Enter quantity to sell: ");
        int quantity = sc.nextInt();

        if (quantity <= 0) {

            System.out.println("Quantity must be greater than 0.");
            return;
        }

        if (quantity > holding.getQuantity()) {

            System.out.println("You don't have enough shares.");
            return;
        }

        Stock stock = findStock(symbol);

        double totalAmount = stock.getPrice() * quantity;

        balance += totalAmount;

        holding.removeShares(quantity);

        if (holding.getQuantity() == 0) {
            portfolio.remove(holding);
        }

        String transaction =
                "SOLD " + quantity + " shares of "
                + stock.getSymbol()
                + " at ₹" + stock.getPrice();

        transactions.add(transaction);

        System.out.println("\nStock sold successfully!");
        System.out.println("Amount Received: ₹" + totalAmount);
        System.out.println("Current Balance: ₹" + balance);
    }


    static void displayPortfolio() {

        System.out.println("\n============= PORTFOLIO =============");

        if (portfolio.isEmpty()) {

            System.out.println("Your portfolio is empty.");
            return;
        }

        double totalInvestment = 0;
        double currentValue = 0;

        System.out.printf("%-10s %-10s %-15s %-15s%n",
                "Symbol", "Quantity", "Avg Price", "Current Value");

        System.out.println("------------------------------------------------");

        for (Holding holding : portfolio) {

            Stock stock = findStock(holding.getSymbol());

            double investment =
                    holding.getQuantity()
                    * holding.getAveragePrice();

            double value =
                    holding.getQuantity()
                    * stock.getPrice();

            totalInvestment += investment;
            currentValue += value;

            System.out.printf(
                    "%-10s %-10d ₹%-14.2f ₹%-14.2f%n",
                    holding.getSymbol(),
                    holding.getQuantity(),
                    holding.getAveragePrice(),
                    value
            );
        }

        double profitLoss = currentValue - totalInvestment;

        System.out.println("------------------------------------------------");

        System.out.printf("Total Investment : ₹%.2f%n",
                totalInvestment);

        System.out.printf("Current Value    : ₹%.2f%n",
                currentValue);

        System.out.printf("Profit/Loss      : ₹%.2f%n",
                profitLoss);
    }


    static void displayBalance() {

        System.out.println("\n========== ACCOUNT BALANCE ==========");

        System.out.printf("Available Cash: ₹%.2f%n", balance);

        double portfolioValue = calculatePortfolioValue();

        System.out.printf("Portfolio Value: ₹%.2f%n",
                portfolioValue);

        System.out.printf("Total Account Value: ₹%.2f%n",
                balance + portfolioValue);
    }

    
    static double calculatePortfolioValue() {

        double total = 0;

        for (Holding holding : portfolio) {

            Stock stock = findStock(holding.getSymbol());

            total += holding.getQuantity()
                    * stock.getPrice();
        }

        return total;
    }


    static void displayTransactions() {

        System.out.println("\n========= TRANSACTION HISTORY =========");

        if (transactions.isEmpty()) {

            System.out.println("No transactions yet.");
            return;
        }

        for (int i = 0; i < transactions.size(); i++) {

            System.out.println(
                    (i + 1) + ". " + transactions.get(i)
            );
        }
    }

    
    static void updateStockPrice() {

        displayStocks();

        System.out.print("\nEnter stock symbol: ");
        String symbol = sc.next();

        Stock stock = findStock(symbol);

        if (stock == null) {

            System.out.println("Stock not found.");
            return;
        }

        System.out.print("Enter new price: ");
        double newPrice = sc.nextDouble();

        if (newPrice <= 0) {

            System.out.println("Price must be greater than 0.");
            return;
        }

        stock.setPrice(newPrice);

        System.out.println(
                "Stock price updated successfully!"
        );
    }

    
    static void saveTransactions() {

        try {

            FileWriter writer =
                    new FileWriter("transactions.txt");

            for (String transaction : transactions) {

                writer.write(transaction + "\n");
            }

            writer.close();

            System.out.println(
                    "Transaction history saved successfully."
            );

        } catch (IOException e) {

            System.out.println(
                    "Error while saving transactions."
            );
        }
    }


    static void loadTransactions() {

        try {

            File file = new File("transactions.txt");

            if (!file.exists()) {
                return;
            }

            Scanner fileScanner =
                    new Scanner(file);

            while (fileScanner.hasNextLine()) {

                transactions.add(
                        fileScanner.nextLine()
                );
            }

            fileScanner.close();

        } catch (IOException e) {

            System.out.println(
                    "Error while loading transactions."
            );
        }
    }
}