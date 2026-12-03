import java.util.Scanner;
public class App {

//in for loops we start with i = starting condition,
//then we write the condition that we repeat for a slong as its true
//then the increment
/*public static String reverse(String x){  
    String answer = "";
    for(int i= x.length()-1; i >= 0; i--){
        answer += x.substring(i, i+1);

    }
    return answer;
} 

public static int reverse(int x){
    int answer = 0;
    for(int i=100; i>=1; i--){
        answer = i;
    }
    return answer;
}*/

    public static void main(String[] args) throws Exception {
        //System.out.println(reverse("hello"));
        //System.out.println(reverse(100));
        //for(int i=100; i>=1; i--){
            //System.out.println(i);
        //}

        for(int i=1; i<11; i++){
            for (int j=1; j< 11; j++){
                System.out.print(i*j + " ");
            }
            System.out.println();
        }
    }
}
