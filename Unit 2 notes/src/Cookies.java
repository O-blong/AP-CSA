public class Cookies {
    private int calories;
    private String flavor;
    private boolean isGood;
    private int weight;

public Cookies() {
    calories = 0;
    flavor = "";
    isGood = false;
    weight = 0;
}

public Cookies(int calories, String flavor, boolean isGood, int weight) {
    this.calories = calories;
    this.flavor = flavor;
    this.isGood = isGood;
    this.weight = weight;
}

//Setters
public void setCalories(int calories){
    this.calories = calories;
}
public void setFlavor(String flavor){
    this.flavor = flavor;
}
public void setIsGood(boolean isGood){
    this.isGood = isGood;
}
public void setWeight(int weight){
    this.weight = weight;
}

//Getters
public int getCalories(){
    return this.calories;
}
public String getFlavor(){
    return this.flavor;
}
public boolean getIsGood(){
    return this.isGood;
}
public int getWeight(){
    return this.weight;
}

public String toString(){
    return "Calories: " + calories + "\n Flavor: " + flavor + "\n Good? " + isGood + "\n Weight: " + weight;

}
public boolean equals(Cookies a){
    if(this.calories == a.calories && this.weight == a.weight && this.flavor.equals(a.flavor) && this.isGood == a.isGood){
        return true;
    }
    else{
        return false;
    }
    /*if (this.calories == a.getCalories()) {
        if(this.weight == a.getWeight()){
            if(this.flavor == a.getFlavor()){
                if(this.isGood == a.getIsGood()){
                    return true;
                }
                else{
                    return false;
                }
            }
            else{
                return false;
            }
        }
        else{
            return false;
        }
    }
    else{
        return false;
    }*/
}
}
