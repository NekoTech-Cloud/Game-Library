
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
    public MultiPlayer(String title, AgeRating ageRating, Platform[] platforms, Genre genres)
    {
        super(title, ageRating, platforms, genres);
        numOfPlayers = "1-4";
    }

    /**
     * An example of a method - replace this comment with your own
     *
     */
    public void sampleMethod(int y)
    {
        
    }
    
    @Override
    public String toString() {
        return "|" + title + "|\n" +
               "Genre: " + genre + "\n" +
               "Age Rating: " + ageRating + "\n" +
               "Platforms: " + printPlatforms() + "\n" + 
               "Number of Players: " + numOfPlayers;
    }
}