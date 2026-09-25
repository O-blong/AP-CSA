import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner s1 = new Scanner(System.in);

        //Intro and User input for numbers and letters
        System.out.println("Welcome User!");
        System.out.println("Please input two numbers and two words.");

        System.out.println("Enter in the first number: ");
        double x = s1.nextDouble();
        System.out.println("Enter in the second number: ");
        double y = s1.nextDouble();
        
        System.out.println("Enter in the first word: ");
        s1.nextLine();
        String text1 = s1.nextLine();
        System.out.println("Enter in the second word: ");
        String text2 = s1.nextLine();

        //Calculator
        Calculator c = new Calculator();
        Calculator c1 = new Calculator(x,y);
        //Add
        System.out.println("Sum: " + c1.add());
        //Subtraction
        System.out.println("Difference: " + c1.Subtract());
        //Multiply
        System.out.println("Product: " + c1.multiply());
        //Division
        System.out.println("Quotient: " + c1.division());
        //Power
        System.out.println("Power: " + c1.power());
        //Absolute difference
        System.out.println("Absolute Difference: " + c1.absoluteDifference());
        //Square root
        System.out.println("Square Root of Sum: " + c1.squareRootOfSum());
        //Random number between num1 and num2
        System.out.println("Random Number: " + c1.randomBetweenNums());

        //String Manipulator
        StringManipulator sm = new StringManipulator();
        StringManipulator sm1 = new StringManipulator(text1,text2);

        //Combine text1 and text2
        System.out.println("Combined: " + sm1.combineStrings());
        //Combined length
        System.out.println("Combined Length: " + sm1.getCombinedLengths());
        //First half
        System.out.println("First Half: " + sm1.firstHalf());
        //Index of Letter
        System.out.println("Index of Letter: " + sm1.indexOfFirstLetter());
        //Swapped
        System.out.println("Swapped: " + sm1.swapFirstAndSecondHalf());
    }
}
