import java.util.Timer;
import java.util.TimerTask;
public class savingsAccount{
    private double balance;
    private String username;
    private int accountNum;
    private double interestRate;

    public savingsAccount(){
        balance = 0;
        username = "";
        accountNum = 0;
        interestRate = 0.0;
    }
    public savingsAccount(double balance, String username, int accountNum, double interestRate){
        //start a timer
        this.balance = balance;
        this.username = username;
        this.accountNum = accountNum;
        this.interestRate = interestRate;
    }

    //Pretend Getters and Setters are here

    //withdraw
    public void withdraw(double w){
        if(balance > w){
            balance = balance - w;
        }
        else{
            balance = 0;
        }
    }
    //deposit
    public void deposit(double d){
        balance += d;
    } 
    //check the Balance
    public double checkBalance(){
        //check the timer
        calcInterest();
        //reset timer to 0
        return balance;
    }
    //Calculate Interest
    private void calcInterest(){
        balance = balance * (1+interestRate);
    }

    //function that is affiliated enough with savings account to be encapsulated with it but not directly related to any one savings account

    public static void bankMotto(){
        System.out.println("good people to bank with");
    }

}