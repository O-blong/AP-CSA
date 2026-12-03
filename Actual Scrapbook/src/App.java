/* Use of multiple methods, definitions for void, static, and pow. */
import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        System.out.println(new Score("Ada"));
        
        /*
        int[] firstArray = {12,13,14,15,16};
        int[] tempArray = new int [firstArray.length];
        
        for(int i = 0; i<firstArray.length;i++){
            tempArray[i] = firstArray[firstArray.length - (i+1)];
        }
        
        for(int i = 0;i<firstArray.length;i++){
            firstArray[i] = tempArray[i];
        }
        
        for(int i = 0; i<firstArray.length; i++){
            System.out.println(tempArray[i]);
        }*/

        // New Stuff
       /*int[] second = {12,13,14,15,16};
       int[] temp2 = new int [second.length];

       //shift to the right
       for(int i = 0; i<second.length -1; i++){
            temp2[i+1] = second[i];
       }
       temp2[0] = second[second.length-1];
       second = temp2;

       //shift to the left
       int[]third = {12,13,14,15,16};
       int []temp3 = new int[third.length];

       for(int i =1; i<second.length;i++){
        temp3[i-1] = third[i];
       }
       temp3[third.length] = third[0];
       third = temp3;

       //printing
       for(int i = 0; i<second.length; i++){
            System.out.println(second[i]);
       }
        //Unit 2 HW 2.7
        //HW2Point7 h1 = new HW2Point7();
        //System.out.println(h1.removeVowels("hello"));
        
        /*Unit 2 HW 2.3
        Scanner s1 = new Scanner(System.in);
        String movieTitle = s1.nextLine();
        int timeOfTheShow = s1.nextInt();
        int viewerAge = s1.nextInt();

        MovieTicket m1 = new MovieTicket(movieTitle, timeOfTheShow, viewerAge);
        

        int totalPrice = m1.calculatePrice();
        System.out.println(totalPrice);
    
    
    /*public static void sum(int a, int b){
        
    }
    public static void main(String[] args) throws Exception {
        //Method Type 1
        Scanner s1 = new Scanner(System.in);
        s1.nextLine(); //not static (and in another file)

        //Method type 2
        sum(1,2); //static in this current file
        sum(2,3); //static
        int x = 44;
        int z = 6;
        System.out.println(x);

        //Method type 3 
        double y = Math.pow(6,3);
        System.out.println(y);
        System.out.println(Math.pow(6,3)); //static in another file*/
        /*int p = 17;
    double q = 4.0;
     p += 5;
     p /= 2;
     q *= p;
        //q -= p % 4;
        q = (p % 4) - q;
        System.out.println(p);
        System.out.println(q);*/
    //}
   /*  public static void main(String[] args) throws Exception {
        for( int j = 1; j <= 5; j++) {
  for(int k = 1; k <= 5; k++) {
    System.out.print(j + " ");
  }
  System.out.println();
}
*/
        
        //boolean boo = true;
        //int answer = 10;
        //if(boo) {
	     //   System.out.println(answer++);
        //}
        //else {
	       // answer--;
        //}

        
        //String robot = "robot";
        //String plane = robot.substring(robot.length()/2);
        //System.out.println(plane);
    }
}
