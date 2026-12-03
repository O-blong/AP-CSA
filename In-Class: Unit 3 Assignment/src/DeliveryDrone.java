public class DeliveryDrone {
    private String ID;
    //Maximum Payload(kg)
    private int mP;
    //battery level
    private int batLvl;
    //packages loaded
    private int load;
    //Individual deleveries made.
    private int deliveries;
    //All Drone deleveries made.
    private static int aDeliveries = 0;

    public DeliveryDrone(String ID, int maxP){
        this.ID = ID;
        this.mP = maxP;
        batLvl = 100;
        load = 0;
        deliveries = 0;
    }

    public boolean loadPackage(int weight){
        if(weight > 0 && load + weight < mP){
            load = weight;
            return true;
        }
        return false;
    }
    
    public boolean makeDelivery(int distance){
        if(distance > 0){
            int cost = distance * (2 + (int)(load/5));
            if(distance > 0){
                if(load > 0 && cost > distance){
                    batLvl -= cost;
                    load = 0;
                    deliveries++;
                    aDeliveries++;
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public void recharge(int amount){
        if(amount>0){
        batLvl += amount;
        }
    }

    public int getBattery(){
        return batLvl;
    }
    public int getDeliveries(){
        return deliveries;
    }
    public String getStatus(){
        return "\"" + ID + ": " + batLvl + "% battery, " + load + " kg loaded, " + deliveries + " deliveries\".";
    }
    public static int getFleetDeliveries(){
        return aDeliveries;
    }
}
