import java.util.ArrayList;
import java.util.Arrays;
/**
 * Write a description of class GameLibrary here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GameLibrary
{
    private ArrayList<Game> library;
    private ArrayList<GameSession> gameSessions;
    private GameSession currentSession;

    /**
     * Constructor for objects of class GameLibrary
     */
    public GameLibrary()
    {
        library = new ArrayList<>();
        gameSessions = new ArrayList<>();
    }

    /**
     * An example of a method - replace this comment with your own
     *
     * @param  y  a sample parameter for a method
     * @return    the sum of x and y
     */
    public void printLibraryDetails()
    {
        for (Game game : library) {
            System.out.println(game);
        }
    }
    
    public void listAllGames() 
    {
        
    }
    
    public ArrayList<Game> listTopRatedGames() 
    {
        return library; //Temp until coded
    }
    
    public void addGame(Game game) {
        library.add(game);
    }
    
    public void addTestGames() {
        //Temporary until fix is found
        Platform[] platforms = {Platform.PC, Platform.CONSOLE, Platform.MOBILE};
        library.add(new Game("Minecraft", AgeRating.E10, platforms, Genre.SANDBOX));
        Platform[] platform = {Platform.PC, Platform.CONSOLE};
        library.add(new Game("Hollow Knight: Silksong", AgeRating.E10, platform, Genre.ADVENTURE));
    }
}