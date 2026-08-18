interface Payment {
    void pay(double amount);
}

class UPI implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs. " + amount + " using UPI.");
    }
}

public class InterfaceExample {
    public static void main(String[] args) {
        Payment payment = new UPI();
        payment.pay(1000);
    }
}
