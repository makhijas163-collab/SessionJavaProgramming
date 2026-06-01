public class Calculator {
    // Properties/attributes
    String color = "Red";
    int size = 15;
    int i = 10;
    int j = 20;
    int k;
// Simple methods
    public void add() {
        k = i + j;
        System.out.println("Sum=" + k);
    }

    public void sub() {
        k = i - j;
        System.out.println("Sub=" + k);
    }

    public static void main(String[] args) {
        // Obj
        Calculator casio = new Calculator();
        System.out.println(casio.color);
        System.out.println(casio.size);
        casio.add();
        casio.sub();
    }
}
