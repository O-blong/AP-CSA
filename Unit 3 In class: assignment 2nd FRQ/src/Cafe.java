public class Cafe {
    private String name;
    private int stars;
    private int freeDrinks;
    private static boolean doubleStars = false;

    public Cafe(String name){
        this.name = name;
        stars = 0;
        freeDrinks = 0;
    }

    public int addStars(int purchase){
        if(purchase >= 2){
            if(doubleStars = true){
                for(int i = 0;i > purchase;i+=2){
                    stars+=2;
                }
            }
            else{
                for(int i = 0;i > purchase;i+=2){
                    stars++;
            }
            }
        }
        return stars;
    }

    public boolean redemmFreeDrink(){
        if(stars >= 10){
            freeDrinks++;
            return true;
        }
        return false;
    }

    //getters
    public int getStars(){
        return stars;
    }
    public int getFreeDrinks(){
        return freeDrinks;
    }

    //setters
    public void setDoubleStars(boolean doubleStars){
        this.doubleStars = doubleStars;
    }

    public String cardSummary(){
        return name + ": " + stars + " stars, " + freeDrinks + " free drinks. ";
    }

}
