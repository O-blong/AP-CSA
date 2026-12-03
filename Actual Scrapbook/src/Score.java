public class Score {
    private String player;
    private int points;
    private boolean bonus;
 
    public Score(String p)
    {
        player = p;
    }
 
    public String toString()
    {
        return player + " " + points + " " + bonus;
    }
}
