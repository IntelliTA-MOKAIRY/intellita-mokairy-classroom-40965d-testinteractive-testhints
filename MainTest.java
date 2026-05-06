public class MathTest {
    public void testAdd() {
        int result = Calculator.add(2, 3);
        if (result != 5) {
            throw new RuntimeException("Expected 5 but got " + result);
        }
    }
}
