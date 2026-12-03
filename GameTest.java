/**
 * Write a description of class GameTest here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GameTest
{
    public static void testNullStringPlatforms() {
        System.out.println("Starting test");
        //Test for null exception in toString() Game override & printPlatforms()
        Game nullPlatformsGame = new Game("Super Mario Galaxy 3", AgeRating.E10, null, Genre.ADVENTURE);
        
        String result = nullPlatformsGame.printPlatforms();
        System.out.println("Null platforms test result: [" + result + "]");
        
        if (result == null) {
            System.out.println("FAIL: printPlatforms() returned null");
        }
        
        System.out.println(nullPlatformsGame.toString());
    }
    
    public static void testGameEquals() {
        System.out.println("Starting test");
        Game game1 = new Game("Super Mario Galaxy 3", AgeRating.E10, new Platform[]{Platform.CONSOLE}, Genre.PLATFORMER);
        Game game2 = new Game("Super Mario Galaxy 3", AgeRating.E10, new Platform[]{Platform.CONSOLE}, Genre.PLATFORMER);
        
        if (!(game1.equals(game2))){
            System.out.println("FAIL: equals() returned false");
        } else {
            System.out.println("SUCCESS: equals() returns true");
        }
        
        System.out.println(game1.equals(game2));
    }
    
    public static void testSubclassGameEquals() {
        System.out.println("Starting test");
        Game game1 = new Game("Super Mario Galaxy 3", AgeRating.E10, new Platform[]{Platform.CONSOLE}, Genre.PLATFORMER);
        MMO game2 = new MMO("Super Mario Galaxy 3", AgeRating.E10, new Platform[]{Platform.CONSOLE}, Genre.PLATFORMER, "America");
        
        if (!(game1.equals(game2))){
            System.out.println("SUCCESS: equals() returns false");
        } else {
            System.out.println("FAIL: equals() returns true");
        }
        
        System.out.println(game1.equals(game2));
    }
    
}