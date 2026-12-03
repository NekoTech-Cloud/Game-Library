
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
    
    @Override
    public boolean equals(Object obj) {
        //Temporary, to be written later
        return false;
    }
    
    public String getNumOfPlayers() {
        return numOfPlayers;
    }
    
    public void setNumOfPlayers(String numOfPlayers) {
        this.numOfPlayers = numOfPlayers;
    }
}