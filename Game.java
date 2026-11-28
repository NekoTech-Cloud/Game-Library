import java.util.ArrayList;
/**
 * Write a description of class Game here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Game
{
    private String title;
    private Genre genre;
    private AgeRating ageRating;
    
    private Platform[] platforms;
    private ArrayList<Integer> ratings;
    
    /**
     * Constructor for objects of class Game
     */
    public Game(String title, AgeRating ageRating, Platform[] platforms, Genre genre) {
        this.title = title;
        this.ageRating = ageRating;
        this.platforms = platforms;
        this.genre = genre;
    }

    /**
     * An example of a method - replace this comment with your own
     *
     */
    public String getTitle() {
        return title;
    }
    
    public AgeRating getAgeRating() {
        return ageRating;
    }
    
    public Platform[] getPlatforms() {
         return platforms;
    }
    
    public Genre getGenre() {
        return genre;
    }
    
    public String printPlatforms() {
        String platformString = "";
        if (platforms == null) {
            return platformString;
        }
        for (Platform platform : platforms) {
            platformString += platform + ", ";
        }
        return platformString.trim();
    }
    
    public void addRating(int rating) {
        ratings.add(rating);
    }

    @Override
    public String toString() {
        return title + " | " + ageRating + " | " + printPlatforms() + " | " + genre;
    }
}