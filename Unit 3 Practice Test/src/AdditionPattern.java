public class AdditionPattern{
    private int fpi;
    private int spi;
    private static int nextNum = 0;
    
    public AdditionPattern(int fpi,int spi){
    	this.fpi = fpi;
        this.spi = spi;
    }
    
    public int currentNumber(){
    	return fpi + nextNum;
    }
    
    public int next(){
    	nextNum = nextNum + spi;
        return nextNum;
    }
    
    public int prev(){
    	if(nextNum > 0){
        	nextNum = nextNum - spi;
            return nextNum;
        }
        return 0;
    }
 
}