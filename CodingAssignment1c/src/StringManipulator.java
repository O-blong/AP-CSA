public class StringManipulator {
    private String text1;
    private String text2;

   //Default Constructor
   public StringManipulator(){
    text1 = "";
    text2 = "";
   }
   
   //Patameter Constructor
   public StringManipulator(String t1, String t2){
    text1 = t1;
    text2 = t2;
   }
    //Combine String constructor
    public String combineStrings(){
        return text1 + text2;
    }
    //Length of Text1 + Text2 Constructor
    public int getCombinedLengths(){
        return text1.length() + text2.length();
    }
    //First half of each text constructor
    public String firstHalf(){
        return text1.substring(0, text1.length()/2);
    }
    //Returns the index of the first letter of text2 in text1 constructor
    public int indexOfFirstLetter(){    
        return text1.indexOf(text2.substring(0,1));
    }
    //Swaping the first and second halft of text1 constructor
    public String swapFirstAndSecondHalf(){
        return text1.substring(text1.length()/2) + text1.substring(0, text1.length()/2);
    }
}
