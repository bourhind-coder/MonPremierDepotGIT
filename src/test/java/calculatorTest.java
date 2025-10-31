import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class calculatorTest {

    @Test
    public void verifierAddition() {
        calculator ca = new calculator();
        int a = ca.add(5, 5);
        Assertions.assertEquals(11, a, " les valeurs sont diff");

    }

    @Test
    public void verifierSoustraction() {
        calculator ca = new calculator();
        int a = ca.sub(5, 5);
        Assertions.assertEquals(0, a);

    }
}