public class Unit2HW2point8 {
    public void rightTriangle(int width){
        System.out.println("width: " + width);
        for( int j = 1; j <= 5; j++) {
            for(int k = 1; k <= j; k++) {
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }
}
