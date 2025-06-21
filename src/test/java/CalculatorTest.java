import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    
    @Test
    public void testAddition() {
        Calculator calc = new Calculator();
        int result = calc.add(2, 3);
        
        assertEquals(5, result, "2 + 3 should equal 5");
        assertTrue(result > 0, "Result should be positive");
    }
    
    @Test
    public void testMultipleThings() {
        Calculator calc = new Calculator();
        
        // Check multiple things at once
        assertAll("calculator operations",
            () -> assertEquals(4, calc.add(2, 2)),
            () -> assertEquals(0, calc.subtract(5, 5)),
            () -> assertEquals(6, calc.multiply(2, 3))
        );
    }
} 