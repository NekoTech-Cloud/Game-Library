import java.util.Objects;
import java.util.Arrays;
/**
 * Write a description of class MMO here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MMO extends Game
{
    String server;

    /**
     * Constructor for objects of class MMO
     */
    public MMO(String title, AgeRating ageRating, Platform[] platforms, Genre genres, String server)
    {
        super(title, ageRating, platforms, genres);
        this.server = server;
    }
    
    public MMO()
    {
    
    }

    @Override
    public String getSessionMessage(String player){
        return player + " started playing " + title + " on server: " + server + ".";
    }
    
    @Override
    public String toString() {
        return "|" + title + "|\n" +
               "Genre: " + genre + "\n" +
               "Age Rating: " + ageRating + "\n" +
               "Platforms: " + printPlatforms() + "\n" + 
               "Rating: " + getAverageRating() + " stars " + "\n" +
               "Server: " + server;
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
        MMO other = (MMO) obj;
        return Objects.equals(title, other.title)
                && Objects.equals(ageRating, other.ageRating)
                && Objects.equals(genre, other.genre)
                && Arrays.equals(platforms, other.platforms)
                && Objects.equals(server, other.server);
    }
    
    //Generic Getter
    public String getServer() {
        return server;
    }
    
    //Generic Setter
    public void setServer(String server) {
        this.server = server;
    }
}