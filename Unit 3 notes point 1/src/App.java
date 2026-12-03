public class App {
    public static void main(String[] args) throws Exception {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle();
        r1.equals(r2);

        Rectangle.getArea(r1);
        r1.getArea();

        r1.greaterArea(r2);
    }
}
