class Calculator {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class OverloadingExample {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        System.out.println("Two numbers: " + calculator.add(10, 20));
        System.out.println("Three numbers: " + calculator.add(10, 20, 30));
    }
}
