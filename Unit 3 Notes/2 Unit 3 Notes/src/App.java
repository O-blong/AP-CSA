public class App {
    //if you write no constructors, java will halucinate the default constructor for you.
    //if you write any contrusctor, it will not hallucinate any constructor for you.
    public static void main(String[] args) throws Exception {
        
        Power p1 = new Power("flight", 90);
        Power p2 = new Power("x-ray vision", 40);
        Power p3 = new Power("speed",10);

        Superhero3 s1 = new Superhero3("jacob", p2);
        Superhero3 s2 = new Superhero3("ishmael", p3);
        Superhero3 s3 = new Superhero3("ryan", p3);
        Superhero3 s4 = new Superhero3("kamran",p2);
        
        System.out.println(Superhero3.getNumSuperheroes());
        s1.getNumSuperheroes();
        
        
    }
}
