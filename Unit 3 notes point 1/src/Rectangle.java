public class Rectangle {
    private int length;
    private int width;
    
    //special method: constructor
    //first method in a reference type class
    //define the value for 
    public Rectangle(){
        length = 0;
        width = 0;
    }
    //create a constructor with parameters
    //Parameters can differentiate methods rather than names
    //method overloading - 2 methods, same name, diff num of parameters
    public Rectangle(int x, int y){
        length = x;
        width = y;
    }
    //This is not a constructor, so it's not special
    //it needs descriptive words
    //This will only be called on a preexisting rectangle object, so it's not static
    public double calcArea(){
        //return means sending something outside of the method
        return length*width;
    }

    public double calcPerimeter(){
        return ((2*length)+(2*width));
    }

    //getters and setters
    //accessors and mutators
    //these are public methods that allow us to see and modify private attributesC
    public int getLength(){
        return length;
    }
    public void setLength(int l){
        if(l>=0){
        length = l;
        
        }
    }

    public int getWidth(){
        return width;
    }

    public void setWidth(int w){
        if(w>=0){
            width = w;
        }
    }

    //Added Code
    public boolean equals(Rectangle r){
        if(this.length == r.length && this.width == r.width){
            return true;
        }
        return false;
    }
    
    public static double getArea(Rectangle r){
        return r.length * r.width;
    }

     public double getArea(){
        return length*width;
    }
    public boolean greaterArea(Rectangle r){
        return getArea(this) > getArea(r);
    }
    
    //Old Code
     public String toString(){
        return "length is: " + length + "width is: " + width;
    }

}
