public class HW2Point7 {
    public String removeVowels(String parameter){
        String result = "";
        for(int i = 0; i < parameter.length(); i++){
            String portion = parameter.substring(i, i+1);
            if(!(((portion.equals("a")||portion.equals("e"))||(portion.equals("i")||portion.equals("o")))||portion.equals("u"))){
                result += portion;
            }
        }
        
        return result;
    }
}
