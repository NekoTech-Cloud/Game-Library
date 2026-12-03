
/**
 * Write a description of class GameTest here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GameTest
{
    public static void testNullStringPlatforms() {
        //Test for null exception in toString() Game override & printPlatforms()
        Game nullPlatformsGame = new Game("Super Mario Galaxy 3", AgeRating.E10, null, Genre.ADVENTURE);
        
        String result = nullPlatformsGame.printPlatforms();
        System.out.println("Null platforms test result: [" + result + "]");
        
        System.out.println(nullPlatformsGame.toString());
    }
    
    
}