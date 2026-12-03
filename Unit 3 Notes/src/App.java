public class App {
    public static void main(String[] args) throws Exception {
        savingsAccount s1 = new savingsAccount(100.1, "MeMoney", 12345, 0.2);
        s1.withdraw(21);
        s1.checkBalance();

        savingsAccount.bankMotto();

        //if you write no constructors, java will halucinate the default constructor for you.
        //if you write any contrusctor, it will not hallucinate any constructor for you.
    }
}
