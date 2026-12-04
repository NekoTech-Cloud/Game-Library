

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class GameSessionTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class GameSessionTest
{
    /**
     * Default constructor for test class GameSessionTest
     */
    public GameSessionTest()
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
    public void GameSessionTesting()
    {
        Game game1 = new Game("Minecraft", AgeRating.E10, new Platform[] {Platform.PC, Platform.CONSOLE, Platform.MOBILE}, Genre.SANDBOX);
        Game game2 = new Game("Stray", AgeRating.E10, new Platform[]{Platform.PC, Platform.CONSOLE}, Genre.ADVENTURE);
        GameSession gameSess1 = new GameSession(game1, "Sharelle");
        gameSess1.setStartTime(0);
        gameSess1.setEndTime(65000);
        assertEquals(65, gameSess1.getDurationSeconds());
        assertEquals(1, gameSess1.getDurationMinutes());
        assertEquals(false, gameSess1.equals(game2));
        assertEquals("Sharelle played Minecraft for 1minutes.", gameSess1.toString());
        assertEquals(false, gameSess1.isActive());
        gameSess1.start();
        assertEquals(true, gameSess1.isActive());
        gameSess1.stop();
        assertEquals(false, gameSess1.isActive());
        assertEquals(game1, gameSess1.getGame());
        assertEquals("Sharelle", gameSess1.getPlayer());
    }
}

