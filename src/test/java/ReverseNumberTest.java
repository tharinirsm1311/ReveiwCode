
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class ReverseNumberTest {

    @Test
    void testReverse() {

        ReverseNumber obj = new ReverseNumber();

        assertEquals(54321, obj.reverse(12345));
        assertEquals(9876, obj.reverse(6789));
        assertEquals(21, obj.reverse(120));
        assertEquals(5, obj.reverse(5));
    }
}
