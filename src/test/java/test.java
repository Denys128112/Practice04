import org.example.Calculator;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class test {

    @Test
    void Test1(){
        Calculator calculator=new Calculator();
        assertEquals(2, calculator.divide(10,5));
    }
    @Test
    void Test2(){
        Calculator calculator=new Calculator();
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(10, 0);
        });
    }

}
