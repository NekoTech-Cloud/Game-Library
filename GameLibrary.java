import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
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
    private Scanner scan;

    /**
     * Constructor for objects of class GameLibrary
     */
    public GameLibrary()
    {
        library = new ArrayList<>();
        gameSessions = new ArrayList<>();
        scan = new Scanner(System.in);
    }

    public void main (String[] args) {
        //Main Method for CLI
        //Print numerical options, numbers per methods/options
        //Print ID / Index per each Game - and have user use index for actions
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
        for (Game game : library) {
            System.out.println(game.title);
        }
    }

    public void listByGenre(Genre genre) {
        System.out.println("Games with " + genre + ": ");
        for (Game game : library) {
            if (game.genre.equals(genre)) {
                System.out.println(game);
                System.out.println();
            }
        }
    }

    public void listByAgeRatings(AgeRating ageRatings){
        System.out.println("Games with " + ageRatings + ": ");
        for (Game game: library){
            if (game.getAgeRating().equals(ageRatings)){
                System.out.println(game);
                System.out.println();
            }
        }
    }

    public void listByPlatform(Platform platform){
        System.out.println("Games on " + platform + ": ");
        for (Game game: library){
            for (Platform p: game.getPlatforms()){
                if (p.equals(platform)){
                    System.out.println(game);
                    System.out.println();
                }
            }
        }
    }

    public void listByRating(int rating) 
    {
        if (rating > 5 || rating < 1) {
            System.out.println("Invalid rating. Please try again.");
            return;
        }
        System.out.println("Games with " + rating + ": ");
        System.out.println();
        for (Game game: library){
            if (game.rating == rating){
                System.out.println(game);
                System.out.println();
            }
        }
    }

    public void printSessionLog(){
        for (GameSession sessions: gameSessions){
            System.out.println(sessions);
        }
    }
    
    public Game findGame(String title) {
        if (title == null) {
            System.out.println("Please input a valid String");
            return null;
        }
        for (Game game : library) {
            if (game.getTitle().equals(title)) {
                return game;
            }
        }
        return null;
    }
    
    public void addGame(Game game) {
        library.add(game);
    }

    public void addTestGames() {
        library.add(new Game("Minecraft", AgeRating.E10, new Platform[]{Platform.PC, Platform.CONSOLE, Platform.MOBILE}, Genre.SANDBOX));
        library.add(new Game("Hollow Knight: Silksong", AgeRating.E10, new Platform[]{Platform.PC, Platform.CONSOLE}, Genre.ADVENTURE));
        library.add(new Game("Stray", AgeRating.E10, new Platform[]{Platform.PC, Platform.CONSOLE}, Genre.ADVENTURE));
        library.add(new Game("The Legend of Zelda: Breath of the Wild", AgeRating.E10, new Platform[]{Platform.CONSOLE}, Genre.ADVENTURE));
    }
    
    //Game Session Methods
    public void startGameSession(String title, String player) {
        if (currentSession != null) {
            currentSession.stop();
        }
        currentSession = new GameSession(findGame(title), player);
        currentSession.start();
        gameSessions.add(currentSession);
    }
    
    public void stopGameSession(){
        currentSession.stop();
        currentSession = null;
    }

    //Generic Getters
    public ArrayList<GameSession> getGameSessions(){
        return gameSessions;
    }

    public GameSession getCurrentSession(){
        return currentSession;
    }

    public ArrayList<Game> getLibrary(){
        return library;
    }

    //Generic Setters
    public void setGameSessions(ArrayList<GameSession> gameSessions) {
        this.gameSessions = gameSessions;
    }

    public void setGamesSession(GameSession currentSession) {
        this.currentSession = currentSession;
    }

    public void setLibrary(ArrayList<Game> library) {
        this.library = library;
    }
}