import java.util.ArrayList;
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
    protected ArrayList<Integer> ratings;
    
    /**
     * Constructor for objects of class Game
     */
    public Game(String title, AgeRating ageRating, Platform[] platforms, Genre genre) {
        this.title = title;
        this.ageRating = ageRating;
        this.platforms = platforms;
        this.genre = genre;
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
    
    public void addRating(int rating) {
        ratings.add(rating);
    }

    @Override
    public String toString() {
        return "|" + title + "|\n" +
               "Genre: " + genre + "\n" +
               "Age Rating: " + ageRating + "\n" +
               "Platforms: " + printPlatforms();
    }
    
    @Override
    public boolean equals(Object obj) {
        //Temporary, to be written later
        return false;
    }
    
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