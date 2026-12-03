public class accountLibary1 {
    private String inputUserName = "";
    private String inputUserPassword = "";

    public accountLibary1(){
        inputUserName = "";
        inputUserPassword = "";
    }
    public accountLibary1 (String inputUserName, String inputUserPassword){
        this.inputUserName = inputUserName;
        this.inputUserPassword = inputUserPassword;
    }
    public void setinputUserName(String inputUserName){
        this.inputUserName = inputUserName;
    }
    public String getinputUserName(){
        return this.inputUserName;
    }
    public void setinputUserPassword(String inputUserPassword){
        this.inputUserPassword = inputUserPassword;
    }
    public String getinputUserPassword(){
        return this.inputUserPassword;
    }

    
}
