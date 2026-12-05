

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

    /**
     * Tears down the test fixture.
     *
     * Called after every test case method.
     */
    @AfterEach
    public void tearDown()
    {
    }

    @Test
    public void GameGetMethods()
    {
        Game game1 = new Game("Minecraft", AgeRating.E10, new Platform[]{Platform.PC,Platform.CONSOLE}, Genre.SANDBOX);
        assertEquals(AgeRating.E10, game1.getAgeRating());
        assertEquals(Genre.SANDBOX, game1.getGenre());
        assertArrayEquals(new Platform[]{Platform.PC, Platform.CONSOLE}, game1.getPlatforms());
    }
    
    @Test
    public void GameEquals() 
    {
        Game game1 = new Game("Minecraft", AgeRating.E10, new Platform[]{Platform.PC,Platform.CONSOLE}, Genre.SANDBOX);
        Game game2 = new Game("Minecraft", AgeRating.E10, new Platform[]{Platform.PC,Platform.CONSOLE}, Genre.SANDBOX);
        assertEquals(game1.printPlatforms(), game2.printPlatforms());
        assertEquals(game1, game2);
    }
    
    @Test
    public void PrintPlatformsNull() 
    {
        Game game1 = new Game(null, null, null, null);
        assertEquals("", game1.printPlatforms());
    }
}
