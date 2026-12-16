import java.util.Scanner;
import java.util.InputMismatchException;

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
            System.out.println("\n --- Dance Store --- ");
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
                    System.out.println("Total value: £%.2f%n", toalValue(products));
                    break;
                case 0:
                    System.out.println("Bye!");
                default:
                    // invalid number
                    System.out.println("Please try again");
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
            System.out.println((i+1) + ". " + products[i]);
        }
    }

    // buyStock - choose product, amount, show value purchased
    public static void buyStock(Product[] products) {
        Product p = products[chooseProduct(products)];
        int amount = readInt("How many? ");
        double value = p.buyStock(amount);
    }

    // return 0 if zero or less
    if (value > 0) {
        System.out.println("Purchased %d x %s. Total value: £%.2f%n", amount, p.getName(), value);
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
            System.out.printf("");
        } else {
            System.out.printf("");
        }
    }
