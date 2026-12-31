import com.bank.util.ValidationUtil;
import java.math.BigDecimal;

// From the project root:
// javac -d out -sourcepath src tests/ParseAmountTest.java
// java -cp out ParseAmountTest
public class ParseAmountTest {
    public static void main(String[] args) {
        checkAmount(" 500 ", "500.00");
        checkAmount("1.234", "1.23");
        checkAmount("1.235", "1.24");
        checkAmount("0.005", "0.01");

        for (String input : new String[] {null, " ", "abc", "-1", "0", "0.004"}) {
            expectInvalid(input);
        }
    }

    private static void checkAmount(String input, String expected) {
        BigDecimal actual = ValidationUtil.parseAmount(input);
        // BigDecimal.equals checks both the value and the two-decimal scale.
        if (!new BigDecimal(expected).equals(actual)) {
            throw new AssertionError(input + " should yield " + expected + ", got " + actual);
        }
    }

    private static void expectInvalid(String input) {
        try {
            ValidationUtil.parseAmount(input);
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Accepted invalid amount: " + input);
    }
}
