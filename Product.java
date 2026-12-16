public class Product {
    // keep vars private
    private final String name; // no changes made
    private int stockLevel;
    private double price;

    // constructor - this. is just fmiliar & easy to read
    public Product(String name, int stockLevel, double price) {
        this.name = name;
        this.stockLevel = stockLevel;
        this.price = price;
    }

    // buyStock - add new & return total
    public double buyStock(int amount) {
        
        // if zero or less
        if (amount <= 0) {
            return 0.0;
        }

        stockLevel += amount;
        return amount * price;
    }
    
    // sell - check stock level
    public boolean sell(int amount) {

        // if zero or less than availible
        if (amount <= 0 || amount > stockLevel) {
            return false;
        }

        stockLevel -= amount;
        return true;
    }

    // setPrice - new price
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    // getters
    public String getName() {
        return name;
    }

    public int getStockLevel() {
        return stockLevel;
    }

    public double getPrice() {
        return price;
    }

    // toString creating readable product & GBP to 2 decimals
    @Override 
    public String toString() {
        return String.format("%-15s Stock: %-4d Price: £%.2f", name, stockLevel, price);
    }
}
