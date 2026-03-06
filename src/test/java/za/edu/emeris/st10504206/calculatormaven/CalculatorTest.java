
package za.edu.emeris.st10504206.calculatormaven;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class CalculatorTest {
    
    @Test
    void addsTwoNumbers(){
        Calculator calculator = new Calculator();
        assertEquals(2, calculator.add(1,1));
    }
    
    @Test
    void subtractTwoNumbers(){
        Calculator calculator = new Calculator();
        assertEquals(1, calculator.subtract(2,1));
    }
    
    
    
}