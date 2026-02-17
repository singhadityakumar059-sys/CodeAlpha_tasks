import java.io.*;
import java.util.*;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class User {
    String username;
    double balance = 10000;
    HashMap<String, Integer> portfolio = new HashMap<>();
    final String FILE_NAME = "portfolio.txt";

    User(String username) {
        this.username = username;
        loadFromFile();
    }

    void buyStock(Stock stock, int qty) {
        double cost = stock.price * qty;
        if (balance >= cost) {
            balance -= cost;  // FIXED
            portfolio.put(stock.name, portfolio.getOrDefault(stock.name, 0) + qty);
            System.out.println("Bought " + qty + " shares of " + stock.name);
            saveToFile();
        } else {
            System.out.println("Not enough balance!");
        }
    }

    void sellStock(Stock stock, int qty) {
        if (portfolio.getOrDefault(stock.name, 0) >= qty) {
            balance += stock.price * qty;
            portfolio.put(stock.name, portfolio.get(stock.name) - qty);
            System.out.println("Sold " + qty + " shares of " + stock.name);
            saveToFile();
        } else {
            System.out.println("Not enough shares!");
        }
    }

    void showPortfolio() {
        System.out.println("\n--- Portfolio ---");
        for (String s : portfolio.keySet()) {   // FIXED
            System.out.println(s + " : " + portfolio.get(s) + " shares");
        }
        System.out.println("Balance: " + balance);
    }

    void saveToFile() {  // FIXED NAME
        try {
            FileWriter fw = new FileWriter(FILE_NAME);
            fw.write(balance + "\n");
            for (String s : portfolio.keySet()) {  // FIXED
                fw.write(s + "," + portfolio.get(s) + "\n");
            }
            fw.close();
        } catch (IOException e) {
            System.out.println("Error saving file");
        }
    }

    void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists())
            return;

        try {
            BufferedReader br = new BufferedReader(new FileReader(file));  // FIXED
            balance = Double.parseDouble(br.readLine());

            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                portfolio.put(data[0], Integer.parseInt(data[1]));
            }
            br.close();
        } catch (Exception e) {   // FIXED
            System.out.println("Error loading file");
        }
    }
}

public class StockTradingPlatform {   // FIXED NAME
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> market = new ArrayList<>();  // FIXED
        market.add(new Stock("TCS", 3500));
        market.add(new Stock("Infosys", 1500));
        market.add(new Stock("Reliance", 2500));

        User user = new User("Aditya");

        while (true) {
            System.out.println("\n--- Stock Market ---");
            for (int i = 0; i < market.size(); i++) {   // FIXED
                System.out.println((i + 1) + ". " + market.get(i).name + " - " + market.get(i).price);
            }

            System.out.println("4. View portfolio");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            if (choice >= 1 && choice <= 3) {
                Stock selected = market.get(choice - 1);
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();

                System.out.println("1. Buy  2. Sell");
                int action = sc.nextInt();

                if (action == 1)
                    user.buyStock(selected, qty);
                else
                    user.sellStock(selected, qty);

            } else if (choice == 4) {
                user.showPortfolio();
            } else {
                break;
            }
        }
        sc.close();
    }
}
