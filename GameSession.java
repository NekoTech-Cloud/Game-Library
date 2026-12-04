
/**
 * Write a description of class Session here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GameSession
{
    private Game game;
    private String player;
    private long startTime;
    private long endTime;
    private boolean isActive;

    /**
     * Constructor for objects of class GameSession
     */
    public GameSession(Game game, String player)
    {
        this.game = game;
        this.player = player;
        isActive = false;
    }

    public void start(){
        startTime = System.currentTimeMillis();
        isActive = true;
        System.out.println(player + " started playing " + game.getTitle());
    }

    public void stop(){
        endTime = System.currentTimeMillis();
        isActive = false;
        System.out.println(player + " stopped playing " + game.getTitle());
    }
    
    public String toString(){
        return player + " played " + game.getTitle() + " for " + getDurationMinutes() + "minutes.";
    }
    
    public boolean isActive(){
        return isActive;
    }

    //Getter methods
    
    public long getDurationSeconds(){
        return (endTime - startTime) / 1000;
    }
    
    public long getDurationMinutes(){
        return getDurationSeconds() / 60;
    }

    public Game getGame(){
        return game;
    }

    public String getPlayer(){
        return player;
    }
    
    // Setter Methods
    
    public void setStartTime(long startTime){
        this.startTime = startTime;
    }
    
    public void setEndTime(long endTime){
        this.endTime = endTime;
    }

    public void setGame(Game game){
        this.game = game;
    }

    public void setPlayer(String player){
        this.player = player;
    }
}