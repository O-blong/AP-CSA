public class App {
    public static void main(String[] args) throws Exception {
        Money m1 = new Money(100, 25);
        Money m2 = new Money(300, 400);
        Money m3 = new Money(59034, 323232);

        Wallet w1 = new Wallet(true, 10, m1);
        Wallet w2 = new Wallet(false, 50, m2);
        Wallet w3 = new Wallet(true, 9, m3);
        Wallet w4 = new Wallet(false, 5, m1);
    }
}
