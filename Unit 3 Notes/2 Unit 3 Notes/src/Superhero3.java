public class Superhero3 {
    private String name;
    private Power power;
    private static int numSuperheroes = 0; //not specific to any one instantion of superhero
    //name
    //power

    //constructor
    public Superhero3(){
        name = "";
        power = new Power();
        numSuperheroes++;
    }

    public Superhero3(String name, Power p){
        this.name = name;
        this.power = new Power(p.getName(), p.getStrength());
        numSuperheroes++;
    }

    public static int getNumSuperheroes(){
        return numSuperheroes;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return this.name;
    }

    public void setPower(Power power){
        this.power = new Power(power.getName(), power.getStrength());
    }
    public Power getPower(){
        return new Power(power.getName(), power.getStrength());
    }

    public String toString(){
        //return "Name: " + name + "Power: " + power.toString();
        return "Name: " + name + "Power: " + power.getName() + " " + power.getStrength();
    }
   
    public void damageTaken(int x){
        
    }
    
}
