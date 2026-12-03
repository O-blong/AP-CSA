import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner s1 = new Scanner(System.in);
    String userName = "Admin";
    while(true){
        System.out.println("Please enter your username.");
        String entry1 = s1.nextLine();
        if(entry1.equals(userName)){
            break;
        }
        else{
            System.out.println("Incorrect Username.");
        }
    }
    String correctPassword = "password";
    while(true){
        System.out.println("Please enter your password.");
        String entry = s1.nextLine();
        if(entry.equals(correctPassword)){
            break;
        }
        else{
            System.out.println("Incorrect password.");
        }
    }
}
}
