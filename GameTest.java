

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class GameTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class GameTest
{
    /**
     * Default constructor for test class GameTest
     */
    public GameTest()
    {
    }

    /**
     * Sets up the test fixture.
     *
     * Called before every test case method.
     */
    @BeforeEach
    public void setUp()
    {
    }
    
    @Test
    public static void testNullStringPlatforms() {
        System.out.println("Starting Null String Platforms test");
        //Test for null exception in toString() Game override & printPlatforms()
        Game nullPlatformsGame = new Game("Super Mario Galaxy 3", AgeRating.E10, null, Genre.ADVENTURE);
        
        String result = nullPlatformsGame.printPlatforms();
        System.out.println("Null platforms test result: [" + result + "]");
        
        if (result == null) {
            System.out.println("FAIL: printPlatforms() returned null");
        }
        
        System.out.println(nullPlatformsGame.toString());
    }
    
    @Test
     public static void testGameEquals() {
        System.out.println("Starting Game Equals w/ Two Game Objects test");
        Game game1 = new Game("Super Mario Galaxy 3", AgeRating.E10, new Platform[]{Platform.CONSOLE}, Genre.PLATFORMER);
        Game game2 = new Game("Super Mario Galaxy 3", AgeRating.E10, new Platform[]{Platform.CONSOLE}, Genre.PLATFORMER);
        
        if (!(game1.equals(game2))){
            System.out.println("FAIL: equals() returned false");
        } else {
            System.out.println("SUCCESS: equals() returns true");
        }
        
        System.out.println(game1.equals(game2));
    }
    
    @Test
     public static void testSubclassGameEquals() {
        System.out.println("Starting Subclass Game Equals test");
        Game game1 = new Game("Super Mario Galaxy 3", AgeRating.E10, new Platform[]{Platform.CONSOLE}, Genre.PLATFORMER);
        MMO game2 = new MMO("Super Mario Galaxy 3", AgeRating.E10, new Platform[]{Platform.CONSOLE}, Genre.PLATFORMER, "America");
        
        if (!(game1.equals(game2))){
            System.out.println("SUCCESS: equals() returns false");
        } else {
            System.out.println("FAIL: equals() returns true");
        }
        
        System.out.println(game1.equals(game2));
    }

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    }
}