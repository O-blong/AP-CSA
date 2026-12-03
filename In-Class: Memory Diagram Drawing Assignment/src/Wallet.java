public class Wallet {
    private boolean isStollen;
    private int numberOfCards;
    private Money money;

public Wallet(){
    isStollen = false;
    numberOfCards = 0;
    money = new Money();
}
public Wallet(boolean isStollen, int numberOfCards, Money money){
    this.isStollen = isStollen;
    this.numberOfCards = numberOfCards;
    this.money = new Money(money.getDollars(), money.getCoins());
}
//Getters and Setters for isStollen
public void setIsStollen(boolean isStollen){
    this.isStollen = isStollen;
}
public boolean getIsStollen(){
    return isStollen;
}
//Getters and Settters for numberOfCards
public void setNumberOfCards(int numberOfCards){
    this.numberOfCards = numberOfCards;
}
public int getNumberOfCards(){
    return numberOfCards;
}
//Getters and Setterse for money
public void setMoney(Money money){
    this.money = new Money(money.getDollars(), money.getCoins());
}
public Money getMoney(Money money){
    return new Money(money.getDollars(), money.getCoins());
}
}
