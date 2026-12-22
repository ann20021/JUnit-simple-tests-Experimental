import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp(){
        calculator = new Calculator();
    }

    @Test
    void additionTest(){
        int result = calculator.add(7, 8);

        assertEquals(15, result);
    }

    @Test
    void subtractTest(){
        int result = calculator.subtract(10, 3);

        assertEquals(7, result);
    }

    @Test
    void multiplyTest(){
        int result = calculator.multiply(25,3);

        assertEquals(75, result);
    }

    @Test
    void dividedSuccessfulTest(){

        double result = calculator.divide(25,2);

        assertEquals(12.5, result, 0.01);
    }

    @Test
    @DisplayName("Тест деления на ноль")
    void dividevOnZeroTest(){

        assertThrows(ArithmeticException.class, () -> calculator.divide(15, 0));
    }

    //Дополнительно проверю параметризованный тест
    @ParameterizedTest
    @CsvSource({
            "5, 10, 15",
            "-3, 7, 4",
            "0, 0, 0"
    })
    void additionParameterizedTest(int a, int b, int expected){
        assertEquals(expected, calculator.add(a, b));
    }

    //фикс
}
