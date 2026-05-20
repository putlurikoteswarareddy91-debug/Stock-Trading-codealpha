import java.io.*;
import java.util.*;

// ================= STOCK CLASS =================

class Stock {

    private final String symbol;
    private final String company;
    private final double price;

    public Stock(String symbol,
                 String company,
                 double price) {

        this.symbol = symbol;
        this.company = company;
        this.price = price;
    }

    public String getSymbol() {
        return symbol;
    }

    public double getPrice() {
        return price;
    }

    public void display() {

        System.out.printf(
                "%-15s %-25s ₹%.2f\n",
                symbol,
                company,
                price
        );
    }
}

// ================= TRANSACTION CLASS =================

class Transaction {

    private final String type;
    private final String symbol;
    private final int quantity;
    private final double amount;

    public Transaction(String type,
                       String symbol,
                       int quantity,
                       double amount) {

        this.type = type;
        this.symbol = symbol;
        this.quantity = quantity;
        this.amount = amount;
    }

    public void showTransaction() {

        System.out.printf(
                "%-10s %-15s %-10d ₹%.2f\n",
                type,
                symbol,
                quantity,
                amount
        );
    }
}

// ================= PORTFOLIO CLASS =================

class Portfolio {

    private final HashMap<String, Integer> stocks =
            new HashMap<>();

    public void buy(String symbol,
                    int quantity) {

        stocks.put(
                symbol,
                stocks.getOrDefault(symbol, 0)
                        + quantity
        );
    }

    public void sell(String symbol,
                     int quantity) {

        if (stocks.containsKey(symbol)) {

            int oldQty = stocks.get(symbol);

            if (oldQty <= quantity) {

                stocks.remove(symbol);

            } else {

                stocks.put(
                        symbol,
                        oldQty - quantity
                );
            }
        }
    }

    public int getQuantity(String symbol) {

        return stocks.getOrDefault(symbol, 0);
    }

    public void displayPortfolio() {

        System.out.println(
                "\n============== PORTFOLIO =============="
        );

        if (stocks.isEmpty()) {

            System.out.println(
                    "No Stocks Purchased"
            );

            return;
        }

        System.out.printf(
                "%-15s %s\n",
                "STOCK",
                "QUANTITY"
        );

        System.out.println(
                "--------------------------------------"
        );

        for (Map.Entry<String, Integer> entry :
                stocks.entrySet()) {

            System.out.printf(
                    "%-15s %d\n",
                    entry.getKey(),
                    entry.getValue()
            );
        }
    }

    public HashMap<String, Integer> getStocks() {
        return stocks;
    }
}

// ================= USER CLASS =================

class User {

    private final String name;
    private double balance;

    private final Portfolio portfolio;

    private final ArrayList<Transaction> history;

    public User(String name,
                double balance) {

        this.name = name;
        this.balance = balance;

        portfolio = new Portfolio();

        history = new ArrayList<>();
    }

    public void buyStock(Stock stock,
                         int quantity) {

        double total =
                stock.getPrice() * quantity;

        if (total <= balance) {

            balance -= total;

            portfolio.buy(
                    stock.getSymbol(),
                    quantity
            );

            history.add(
                    new Transaction(
                            "BUY",
                            stock.getSymbol(),
                            quantity,
                            total
                    )
            );

            System.out.println(
                    "\nStock Purchased Successfully!"
            );

        } else {

            System.out.println(
                    "\nInsufficient Balance!"
            );
        }
    }

    public void sellStock(Stock stock,
                          int quantity) {

        int available =
                portfolio.getQuantity(
                        stock.getSymbol()
                );

        if (available >= quantity) {

            double total =
                    stock.getPrice() * quantity;

            balance += total;

            portfolio.sell(
                    stock.getSymbol(),
                    quantity
            );

            history.add(
                    new Transaction(
                            "SELL",
                            stock.getSymbol(),
                            quantity,
                            total
                    )
            );

            System.out.println(
                    "\nStock Sold Successfully!"
            );

        } else {

            System.out.println(
                    "\nNot Enough Shares!"
            );
        }
    }

    public void showTransactions() {

        System.out.println(
                "\n============== TRANSACTIONS =============="
        );

        if (history.isEmpty()) {

            System.out.println(
                    "No Transactions Found"
            );

            return;
        }

        System.out.printf(
                "%-10s %-15s %-10s %s\n",
                "TYPE",
                "SYMBOL",
                "QUANTITY",
                "AMOUNT"
        );

        System.out.println(
                "---------------------------------------------------"
        );

        for (Transaction t : history) {

            t.showTransaction();
        }
    }

    public Portfolio getPortfolio() {
        return portfolio;
    }

    public double getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }
}

// ================= MARKET CLASS =================

class Market {

    private final ArrayList<Stock> marketStocks =
            new ArrayList<>();

    public Market() {

        marketStocks.add(
                new Stock(
                        "TCS",
                        "Tata Consultancy",
                        3500
                )
        );

        marketStocks.add(
                new Stock(
                        "INFY",
                        "Infosys",
                        1450
                )
        );

        marketStocks.add(
                new Stock(
                        "HDFC",
                        "HDFC Bank",
                        1700
                )
        );

        marketStocks.add(
                new Stock(
                        "RELIANCE",
                        "Reliance Industries",
                        2800
                )
        );
    }

    public void displayMarket() {

        System.out.println(
                "\n================ MARKET DATA ================"
        );

        System.out.printf(
                "%-15s %-25s %s\n",
                "SYMBOL",
                "COMPANY",
                "PRICE"
        );

        System.out.println(
                "-------------------------------------------------------"
        );

        for (Stock s : marketStocks) {

            s.display();
        }
    }

    public Stock searchStock(String symbol) {

        for (Stock s : marketStocks) {

            if (s.getSymbol()
                    .equalsIgnoreCase(symbol)) {

                return s;
            }
        }

        return null;
    }
}

// ================= FILE MANAGER CLASS =================

class FileManager {

    public static void save(User user) {

        try (FileWriter fw =
                     new FileWriter(
                             "portfolio.txt")) {

            fw.write(
                    "User Name : "
                            + user.getName()
                            + "\n"
            );

            fw.write(
                    "Balance : ₹"
                            + user.getBalance()
                            + "\n\n"
            );

            fw.write(
                    "Portfolio Details\n"
            );

            for (Map.Entry<String, Integer> entry :
                    user.getPortfolio()
                            .getStocks()
                            .entrySet()) {

                fw.write(
                        entry.getKey()
                                + " : "
                                + entry.getValue()
                                + "\n"
                );
            }

            System.out.println(
                    "\nPortfolio Saved Successfully!"
            );

        } catch (IOException e) {

            System.out.println(
                    "\nFile Saving Error!"
            );
        }
    }
}

// ================= MAIN CLASS =================

public class Main {

    public static void main(String[] args) {

        try (Scanner sc =
                     new Scanner(System.in)) {

            Market market = new Market();

            User user =
                    new User(
                            "Koteswarareddy",
                            100000
                    );

            int choice;

            do {

                System.out.println(
                        "\n========== STOCK TRADING PLATFORM =========="
                );

                System.out.println(
                        "1. Display Market Data"
                );

                System.out.println(
                        "2. Buy Stock"
                );

                System.out.println(
                        "3. Sell Stock"
                );

                System.out.println(
                        "4. View Portfolio"
                );

                System.out.println(
                        "5. View Transactions"
                );

                System.out.println(
                        "6. Save Portfolio"
                );

                System.out.println(
                        "7. Exit"
                );

                System.out.print(
                        "\nEnter Choice : "
                );

                choice = sc.nextInt();

                switch (choice) {

                    case 1 -> market.displayMarket();

                    case 2 -> {

                        market.displayMarket();

                        System.out.print(
                                "\nEnter Stock Symbol : "
                        );

                        String buySymbol =
                                sc.next();

                        System.out.print(
                                "Enter Quantity : "
                        );

                        int buyQty =
                                sc.nextInt();

                        Stock buyStock =
                                market.searchStock(
                                        buySymbol
                                );

                        if (buyStock != null) {

                            user.buyStock(
                                    buyStock,
                                    buyQty
                            );

                        } else {

                            System.out.println(
                                    "\nStock Not Found!"
                            );
                        }
                    }

                    case 3 -> {

                        user.getPortfolio()
                                .displayPortfolio();

                        System.out.print(
                                "\nEnter Stock Symbol : "
                        );

                        String sellSymbol =
                                sc.next();

                        System.out.print(
                                "Enter Quantity : "
                        );

                        int sellQty =
                                sc.nextInt();

                        Stock sellStock =
                                market.searchStock(
                                        sellSymbol
                                );

                        if (sellStock != null) {

                            user.sellStock(
                                    sellStock,
                                    sellQty
                            );

                        } else {

                            System.out.println(
                                    "\nStock Not Found!"
                            );
                        }
                    }

                    case 4 -> {

                        user.getPortfolio()
                                .displayPortfolio();

                        System.out.println(
                                "\nAvailable Balance : ₹"
                                        + user.getBalance()
                        );
                    }

                    case 5 -> user.showTransactions();

                    case 6 -> FileManager.save(user);

                    case 7 -> System.out.println(
                            "\nThank You!"
                    );

                    default -> System.out.println(
                            "\nInvalid Choice!"
                    );
                }

            } while (choice != 7);
        }
    }
}