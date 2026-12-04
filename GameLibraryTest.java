import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class GameLibraryTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class GameLibraryTest
{
    /**
     * Default constructor for test class GameLibraryTest
     */
    public GameLibraryTest()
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
    public void GameLibTest()
    {
        GameLibrary gameLibr1 = new GameLibrary();
        gameLibr1.addTestGames();
        gameLibr1.listByGenre(Genre.SANDBOX);
        gameLibr1.startGameSession("Minecraft", "Sharelle");
        gameLibr1.stopGameSession();
        gameLibr1.printSessionLog();
    }
}
