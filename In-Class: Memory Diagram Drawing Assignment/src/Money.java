public class Money {
    private int Dollars;
    private int Coins;

    public Money(){
        Dollars = 0;
        Coins = 0;
    }
    public Money(int Dollars, int Coins){
        this.Dollars = Dollars;
        this.Coins = Coins;
    }

    public void setDollars(int Dollars){
        this.Dollars = Dollars;
    }
    public int getDollars(){
        return Dollars;
    }

    public void setCoins(int Coins){
        this.Coins = Coins;
    }
    public int getCoins(){
        return Coins;
    }
}
