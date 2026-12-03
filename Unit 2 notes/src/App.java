import java.util.Scanner;
public class App {


public static void oneAtATime(String x){
    int length = x.length();
        for(int i =0; i< length; i++){
            System.out.println(x.substring(i,i+1));
        }

    } 
public static String replace(String string, String replace, String add){
    String corrected = "";
    for(int i = 0; i<string.length(); i++){
        if(string.substring(i,i+1).equals(replace)){
            corrected += add;
        }
        else{
            corrected += string.substring(i,i+1);
        }
    }
    return corrected;
}
public static void main(String[] args) throws Exception {
    String x = "hello";
    int length = x.length();
    for (int i=0; i< length; i++){
        System.out.println(x.substring(i,i+1));
    }

     //Scanner s1 = new Scanner(System.in);


    /*String userName = "Admin";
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


     //System.out.println("Hello Stranger! Enter password.");
    //String entry = s1.nextLine();
    /*while(!entry.equals(correctPassword)){
        System.out.println("Hello Stranger! Please reenter the correct password.");
        entry = s1.nextLine();
    }
    System.out.println("Welcome Admin!");*/





        //System.out.println(replace("hello", "e", "r"));
        /*System.out.println("Hello, World!");

        Cookies c1 = new Cookies(1200, "minecraft", true, 1);
        Cookies c2 = new Cookies(1200, "minecraft", true, 1);
        Cookies c3 = new Cookies();

        System.out.println(c1.equals(c2));

        String s1 = "hello";
        String s2 = "hello";
        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));

        String x = "hello";
        for(int i = 0; i <= x.length() -1; i++){
            System.out.println(x.substring(i,i+1));
        }

        */
    }
}
