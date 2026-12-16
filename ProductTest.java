import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ProductTest {
    // compare doubles
    private static final double DELTA = 0.001;

    private Product leotard;

    // before every new test, new product - tests dont clash
    @BeforeEach
    void setUp() {
        leotard = new Product("leotard", 12, 24.99);
    }

    // constructors getters
    @Test
    @DisplayName("Construstor store name, stock level and price")
    void constructorSetsAttritubes() {
        assertEquals("leotard", leotard.getName());
        assertEquals(12, leotard.getStockLevel());
        assertEquals(24.99, leotard.getPrice(), DELTA);
    }

    // buyStock
    @Test
    @DisplayName("buyStock returns total value of stock purchase")
    void buyStockValid() {
        double value = leotard.buyStock(5);
        assertEquals(124.95, value, DELTA); // 5 * 24.99 = 124.95
        assertEquals(17, leotard.getStockLevel()); // 12 + 5 = 17
    }

    // display name
    @Test
    @DisplayName("buyStock 0 returns 0 & price uchanged")
    void buyStockZero() {
        assertEquals(0.0, leotard.buyStock(0), DELTA);
        assertEquals(12, leotard.getStockLevel());
    }

    // sell stock
    @Test
    @DisplayName("ssell is successful & stock level is reduced if in stock")
    void sellValid() {
        assertTrue(leotard.sell(3));
        assertEquals(9, leotard.getStockLevel()); // 12 - 3 = 9
    }

    @Test
    @DisplayName("can sell all remaining stock")
    void sellAll() {
        // largest amount in stock
        assertTrue(leotard.sell(12));
        assertEquals(0, leotard.getStockLevel());
    }

    @Test
    @DisplayName("sell fails if not enough stock & stock unchanged")
    void sellInvalid() {
        // one more that available
        assertFalse(leotard.sell(13));
        assertEquals(12, leotard.getStockLevel());
    }

    @Test
    @DisplayName("sell fails if 0 & stock unchanged")
    void sellZero() {
        assertFalse(leotard.sell(0));
        assertEquals(12, leotard.getStockLevel());
    }

    @Test
    @DisplayName("sell fails if negative & stock unchanged")
    void sellNegative() {
        // validate sell-6 doesnt add 6
        assertFalse(leotard.sell(-6));
        assertEquals(12, leotard.getStockLevel());
    }

    // set price

    @Test
    @DisplayName("setPrice changes the price")
    void setPriceValid() {
        leotard.setPrice(19.50);
        assertEquals(19.50, leotard.getPrice(), DELTA);
    }

    @Test
    @DisplayName("setPrice allows 0 (e.g. a free item)")
    void setPriceZero() {
        leotard.setPrice(0);
        assertEquals(0.0, leotard.getPrice(), DELTA);
    }

    @Test
    @DisplayName("setPrice ignores a negative price")
    void setPriceNegative() {
        leotard.setPrice(-5);
        assertEquals(24.99, leotard.getPrice(), DELTA);
    }

    // toString

    @Test
    @DisplayName("toString returns a string with name, stock level & price, to 2 decimals")
    void toStringFormatting() {
        String text = leotard.toString();
        assertTrue(text.contains("leotard"));
        assertTrue(text.contains("12"));
        assertTrue(text.contains("24.99"));
    }
}

