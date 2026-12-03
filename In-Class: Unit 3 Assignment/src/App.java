public class App {
    public static void main(String[] args) throws Exception {
        DeliveryDrone d1 = new DeliveryDrone("D-7",12);
        System.out.println(d1.loadPackage(5));
        System.out.println(d1.makeDelivery(6));
        System.out.println(d1.getBattery());
        System.out.println(d1.getDeliveries());
        System.out.println(d1.getStatus());
        //System.out.println(d1.getFleetDeliveries());

        System.out.println(" ");

        System.out.println(d1.getBattery());
        d1.recharge(30);
        System.out.println(d1.getBattery());
    }
}
