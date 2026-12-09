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
        for (int i = 0; i < library.size(); i++) {
            System.out.println("ID:" + i + " " + library.get(i) + "\n");
        }
    }

    public void listAllGames() 
    {
        for (int i = 0; i < library.size(); i++) {
            System.out.println("ID:" + i + "| " + library.get(i).getTitle());
        }
    }
    
    public void getGameDetails(int i) {
        System.out.println(library.get(i));
    }

    public void listByGenre(Genre genre) {
        System.out.println("\n" + "Games with " + genre + ": ");
        for (Game game : library) {
            if (game.genre.equals(genre)) {
                System.out.println(game);
                System.out.println();
            }
        }
    }

    public void listByAgeRatings(AgeRating ageRatings){
        System.out.println("\n" + "Games with " + ageRatings + ": ");
        for (Game game: library){
            if (game.getAgeRating().equals(ageRatings)){
                System.out.println(game);
                System.out.println();
            }
        }
    }

    public void listByPlatform(Platform platform){
        System.out.println("\n" + "Games on " + platform + ": ");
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
            System.out.println("\n" + "Invalid rating. Please try again.");
            return;
        }
        System.out.println("\n" + "Games with " + rating + " star ratings: ");
        System.out.println();
        for (Game game: library){
            int gameRating = game.getAverageRating();
            if (gameRating == rating){
                System.out.println(game);
                System.out.println();
            }
        }
    }

    public void printSessionLog(){
        System.out.println("Session Log");
        System.out.println();
        
        for (GameSession sessions: gameSessions){
            System.out.println(sessions);
        }
    }
    
    public Game findGame(String title) {
        if (title == null) {
            System.out.println("\n" + "Please input a valid String");
            return null;
        }
        for (Game game : library) {
            if (game.getTitle().equals(title)) {
                return game;
            }
        }
        return null;
    }
    
    public Game findGame(int id) {
        return library.get(id);
    }
    
    public void addGame(Game game) {
        library.add(game);
    }

    public void addTestGames() {
        library.add(new Game("Minecraft", AgeRating.E10, new Platform[]{Platform.PC, Platform.CONSOLE, Platform.MOBILE}, Genre.SANDBOX));
        library.add(new Game("Hollow Knight: Silksong", AgeRating.E10, new Platform[]{Platform.PC, Platform.CONSOLE}, Genre.ADVENTURE));
        library.add(new Game("Stray", AgeRating.E10, new Platform[]{Platform.PC, Platform.CONSOLE}, Genre.ADVENTURE));
        library.add(new Game("The Legend of Zelda: Breath of the Wild", AgeRating.E10, new Platform[]{Platform.CONSOLE}, Genre.ADVENTURE));
        library.add(new MMO("Final Fantasy XIV", AgeRating.T, new Platform[]{Platform.PC}, Genre.RPG, "NA"));
        library.add(new MultiPlayer("Slay the Spire 2", AgeRating.E10, new Platform[]{Platform.CONSOLE}, Genre.STRATEGY, "1-4"));
        library.add(new Game("Dragon Age: Origins", AgeRating.M, new Platform[]{Platform.CONSOLE, Platform.PC}, Genre.RPG));
        
        //Game Sessions
        gameSessions.add(new GameSession(findGame("Minecraft"), "Sharelle", 65 ));
        gameSessions.add(new GameSession(findGame("Minecraft"), "Maxim", 37 ));
        gameSessions.add(new GameSession(findGame("Stray"), "Elle", 55 ));
        gameSessions.add(new GameSession(findGame("The Legend of Zelda: Breath of the Wild"), "John", 120 ));
        gameSessions.add(new GameSession(findGame("Minecraft"), "Vien", 45 ));
        gameSessions.add(new GameSession(findGame("Stray"), "Maxim", 78 ));
        gameSessions.add(new GameSession(findGame("The Legend of Zelda: Breath of the Wild"), "Maxim", 105 ));
        
        //Ratings for Zelda
        library.get(3).addRating("Max", 5);
        library.get(3).addRating("Oliver", 5);
        library.get(3).addRating("Sharelle", 5);
        library.get(3).addRating("John", 5);
        
        //Ratings for Minecraft
        library.get(0).addRating("Max", 5);
        library.get(0).addRating("Oliver",4);
        library.get(0).addRating("Sharelle", 2);
        library.get(0).addRating("John", 1);
        
        //Ratings for Stray
        library.get(2).addRating("Max", 4);
        library.get(2).addRating("Oliver", 3);
        library.get(2).addRating("Sharelle", 3);
        library.get(2).addRating("John", 4);
        
        //Ratings for Final Fantasy
        
        
        //Ratings for Minecraft
        library.get(4).addRating("Max", 4);
        library.get(4).addRating("Oliver", 4);
        library.get(4).addRating("Sharelle", 4);
        library.get(4).addRating("John", 4);
    }
    
    //Game Session Methods
    public void startGameSession(int id, String player) {
        if (currentSession != null) {
            currentSession.stop();
        }
        currentSession = new GameSession(findGame(id), player);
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