import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Arrays;
/**
 * Write a description of class Game here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Game
{
    protected String title;
    protected Genre genre;
    protected AgeRating ageRating;
    
    protected Platform[] platforms;
    protected HashMap<String, Integer> ratings;
    
    /**
     * Constructor for objects of class Game
     */
    public Game(String title, AgeRating ageRating, Platform[] platforms, Genre genre) {
        this.title = title;
        this.ageRating = ageRating;
        this.platforms = platforms;
        this.genre = genre;
        ratings = new HashMap<>();
    }
    
    public Game() {
        
    }
    
    public String printPlatforms() {
        String platformString = "";
        if (platforms == null) {
            return platformString;
        }
        for (int i = 0; i < platforms.length; i++) {
            platformString += platforms[i];
            //Checks if element is not the last in the list
            if (i < platforms.length - 1) {
                platformString += ", ";
            }
        }
        return platformString;
    }
    
    public void addRating(String player, int rating) {
        ratings.put(player, rating);
    }
    
    public int getAverageRating() {
        //Returns the average of all user ratings
        //Currently Bugged
        //Checks if the collection is empty
        if (ratings == null || ratings.isEmpty()){
            return 0;
        }
        
        int averageRating = 0;
        for (int rating : ratings.values()) {
            averageRating += rating;
        }
        return averageRating / ratings.size();
    }
    
    public String getSessionMessage(String player){
        return player + " started playing " + title + ".";
    }

    @Override
    public String toString() {
        return "|" + title + "|\n" +
               "Genre: " + genre + "\n" +
               "Age Rating: " + ageRating + "\n" +
               "Platforms: " + printPlatforms() + "\n" +
               "Rating: " + getAverageRating() + " stars ";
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
        Game other = (Game) obj;
        return Objects.equals(title, other.title)
                && Objects.equals(ageRating, other.ageRating)
                && Objects.equals(genre, other.genre)
                && Arrays.equals(platforms, other.platforms);
    }
    
    //Generic Getters
    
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
    
    public HashMap<String, Integer> getRatings() {
        return ratings;
    }
    
    //Generic Setters
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setAgeRating(AgeRating agerRating) {
        this.ageRating = ageRating;
    }
    
    public void setPlatforms(Platform[] platforms) {
        this.platforms = platforms;
    }
    
    public void setGenre(Genre genre) {
        this.genre = genre;
    }
}