import java.util.Objects;
import java.util.Arrays;
/**
 * Write a description of class Multiplayer here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MultiPlayer extends Game
{
    // instance variables - replace the example below with your own
    String numOfPlayers;

    /**
     * Constructor for objects of class Multiplayer
     */
    public MultiPlayer(String title, AgeRating ageRating, Platform[] platforms, Genre genres, String numOfPlayers)
    {
        super(title, ageRating, platforms, genres);
        this.numOfPlayers = numOfPlayers;
    }
    
    public MultiPlayer() 
    {
        
    }

    @Override
    public String getSessionMessage(String player){
        return player + " joined a multiplayer lobby in " + title + " for " + numOfPlayers + " players.";
    }
    
    @Override
    public String toString() {
        return "|" + title + "|\n" +
               "Genre: " + genre + "\n" +
               "Age Rating: " + ageRating + "\n" +
               "Platforms: " + printPlatforms() + "\n" + 
               "Rating: " + getAverageRating() + " stars " + "\n" +
               "Number of Players: " + numOfPlayers;
    }
    
    @Override
    public boolean equals(Object obj) {
        //Checks if the obj instance is the same instance
        if (this == obj) {
            return true;
        }
        //Checks if obj is null or if obj is a different class
        if (obj == null || getClass() != obj.getClass()) {
            return false;
          }
        MultiPlayer other = (MultiPlayer) obj;
        return Objects.equals(title, other.title)
                && Objects.equals(ageRating, other.ageRating)
                && Objects.equals(genre, other.genre)
                && Arrays.equals(platforms, other.platforms)
                && Objects.equals(numOfPlayers, other.numOfPlayers);
    }
    
    //Generic Setter
    public String getNumOfPlayers() {
        return numOfPlayers;
    }
    
    //Generic Getter
    public void setNumOfPlayers(String numOfPlayers) {
        this.numOfPlayers = numOfPlayers;
    }
}