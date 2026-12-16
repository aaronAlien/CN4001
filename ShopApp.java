import java.util.InputMismatchException;
import java.util.Scanner;

public class ShopApp {
    // init scanner for user input
    private static Scanner input = new Scanner(System.in);

    public static void main(String args[]) {

        // 5 product arr
        Product[] products = new Product[5];
        products[0] = new Product("Leotard", 12, 24.99);
        products[1] = new Product("Convertible Tights", 20, 9.50);
        products[2] = new Product("Wrap Skirt", 8, 14.00);
        products[3] = new Product("Canvas Flats", 15, 19.99);
        products[4] = new Product("Theraband", 25, 6.76);

        // user choice
        int choice;

        // do/while - menus shows on repeat until user exits/selects 0
        do {
            System.out.println("\n----------\nDance Store\n---------- ");
            System.out.println("1. Display all products");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. Update product price");
            System.out.println("5. View total stock value");
            System.out.println("0. Exit");

            choice = readInt("Select an option: ");

            // switch for each menu option
            switch (choice) {
                case 1:
                    displayAll(products);
                    break;
                case 2:
                    buyStock(products);
                    break;
                case 3:
                    sellStock(products);
                    break;
                case 4:
                    rePrice(products);
                    break;
                case 5:
                    System.out.printf("Total value: £%.2f%n", totalValue(products));
                    break;
                case 0:
                    System.out.println("Bye!");
                default:
                    // invalid number
                    System.out.println("Please try again");
            }
            // add 2 second delay befor menu appears again
            if (choice != 0) {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        } while (choice != 0);

        // scanner close
        input.close();

        // call method to show
        displayAll(products);
    }

    // displayAll - print each product
    public static void displayAll(Product[] products) {
        System.out.println("\n--- Products ---");
        // i + 1 - display 1-5 not 0-4
        for (int i = 0; i < products.length; i++) {
            System.out.println((i + 1) + ". " + products[i]);
        }
    }

    // buyStock - choose product, amount, show value purchased
    public static void buyStock(Product[] products) {
        Product p = products[chooseProduct(products)];
        int amount = readInt("How many? ");
        double value = p.buyStock(amount);

        // return 0 if zero or less
        if (value > 0) {
            System.out.printf("Purchased %d x %s. Total value: £%.2f%n", amount, p.getName(), value);
        } else {
            System.out.println("Amount must be greater than 0.");
        }
    }

    // sellStock - choses, enter amount
    public static void sellStock(Product[] products) {
        Product p = products[chooseProduct(products)];
        int amount = readInt("How many to sell? ");

        // return true if amount valid & in stock
        if (p.sell(amount)) {
            System.out.printf("Sold %d x %s. Stock leftover: %d%n", amount, p.getName(), p.getStockLevel());
        } else {
            System.out.printf("Failed to sell %d x %s. Insufficient stock.%n", amount, p.getName());
        }
    }

    // rePrice - choose product, enter new price
    public static void rePrice(Product[] products) {
        Product p = products[chooseProduct(products)];
        double newPrice = readDouble("Enter new price for " + p.getName() + ": £");

        if (newPrice >= 0) {
            p.setPrice(newPrice);
            System.out.printf("Updated price for %s: £%.2f%n", p.getName(), p.getPrice());
        } else {
            System.out.println("Price must be greater than or equal to 0. Price is unchanged.");
        }
    }

    // totalValue - loop through products & return total value
    public static double totalValue(Product[] products) {
        double total = 0.0;

        // foreach Product p iin products - loop through each product in the array
        for (Product p : products) {
            total += p.getStockLevel() * p.getPrice();
        }
        return total;
    }

    // chooseProduct - display products, read choice, return index
    public static int chooseProduct(Product[] products) {
        displayAll(products);
        int number = readInt("Choose a product (1-" + products.length + "): ");

        // validate with ArrayIndexOutOfBoundsException - if invalid, ask again
        while (number < 1 || number > products.length) {
            System.out.println("Invalid choice. Please try again.");
            number = readInt("Choose a product (1-" + products.length + "): ");
        }
        return number - 1; // back to 0-4 index (not 1-5)
    }

    // readInt - read user in, keep asking if not int handle InputMismatchException
    public static int readInt(String prompt) {

        while (true) {
            System.out.print(prompt);

            try {
                // throw InputMismatchException if not int
                int value = input.nextInt();
                // clear
                input.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Please enter an whole number.");
                // clear invalid input - prevent infinite loop
                input.nextLine();
            }
        }
    }

    // readDouble - read user in, keep asking if not double handle
    // InputMismatchException
    public static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);

            try {
                // throw InputMismatchException if not double
                double value = input.nextDouble();
                // clear
                input.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number e.g. 8.99");
                // clear invalid input - prevent infinite loop
                input.nextLine();
            }
        }
    }
}