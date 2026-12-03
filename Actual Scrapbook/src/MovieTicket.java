public class MovieTicket {
    private String movieTitle;
    private int timeOfTheShow;
    private int viewerAge;

    public MovieTicket(){
        movieTitle = "";
        timeOfTheShow = 19;
        viewerAge = 12;
    }
    public MovieTicket(String movieTitle, int timeOfTheShow, int viewerAge){
        this.movieTitle = movieTitle;
        this.timeOfTheShow = timeOfTheShow;
        this.viewerAge = viewerAge;
    }

    public int calculatePrice(){
        int discount = 0;
        int price = 0;
        int totalPrice = 0;
        
        //calculate discount
        if(timeOfTheShow >= 17){
            discount = 2;
        }
        else{
            discount = 0;
        }
        
        //calculate price
        if(viewerAge >= 12){
            if(viewerAge >= 65){
                price = 7;
            }
            else{
                price = 12;
            }
        }
        else{
            price = 8;
        }

        totalPrice = price - discount;
        return totalPrice;
    }


}
