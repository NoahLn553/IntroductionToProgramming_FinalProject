import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import util.Util;

public class FinalProjectTest {

    @Test
    void toTitleCase_Test() {
        String input = "introduction to programming";
        String expectation = "Introduction To Programming";
        String result = Util.toTitleCase(input);

        Assertions.assertEquals(expectation, result);
    }
}
