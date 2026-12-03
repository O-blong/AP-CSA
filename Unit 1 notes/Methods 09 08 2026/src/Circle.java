public class Circle {
    private int radius = 0;

    public Circle(){
    radius = 0;
}

    public Circle(int x){
        radius = x;
    }
    
    public double calcArea(){
        return Math.pow(radius,2) * Math.PI;
    }

    //getters and setters
    public int getRadius(){
        return radius;
    }
    public void setRadius(int r){
        if(r>=0){
            radius = r;

        }
    }

     //Added Code
    public boolean equals(Circle c){
        if(this.radius == c.radius){
            return true;
        }
        return false;
    }
    
    public static double getArea(Circle c){
        return Math.PI * Math.pow(c.radius, 2);
    }

     public double getArea(){
        return Math.pow(this.radius, 2);
    }
    
    /*public boolean greaterArea(Circle c){
        If(getArea(this) > getArea(c)){
            return true;
        }
        return false;
    }
    */
    
    public boolean greaterArea(Circle c){
        return (getArea(this) > getArea(c));
    
        public String toString(){
        return "radius is " + radius;
    }
    
}
