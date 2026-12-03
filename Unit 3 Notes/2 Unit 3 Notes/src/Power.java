public class Power {
    private String name;
    private int strength;
    public Object getName;

    public Power(){
        name = "";
        strength = 0;
    }
    public Power(String name, int strength){
        this.name = name;
        this.strength = strength;
    }

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }

    public void setStrength(int strength){
        this.strength = strength;
    }
    public int getStrength(){
        return strength;
    }
   
    public String toString(){
        return "Power name: " + name + "\n Strength: " + strength;
    }
}

    

