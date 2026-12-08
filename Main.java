import java.util.Scanner;
/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Main
{
    /**
     * Constructor for objects of class Main
     */
    public Main()
    {

    }

    public static void main (String[] args) {
        Scanner scan = new Scanner(System.in);
        Boolean quit = false;

        GameLibrary library = new GameLibrary(); //Create Library Object
        library.addTestGames(); //Add initial games
        
        //Initial Message
        System.out.println("Welcome to the Game Library.");

        //Main Loop
        while (!quit) {
            printMenu();
            String userInput = scan.nextLine();
            switch (userInput) {
                
                case "1": //Print Library
                    library.printLibraryDetails();
                    break;

                case "2": //List Games
                    library.listAllGames();
                    break;

                case "3": //List Games by Genre
                    boolean found = false; //Used further for validation loops
                    while (!found) {
                        System.out.println("\n" + "Please input a genre in all caps." +
                                           "\n" + "Choices: ADVENTURE, HORROR, ACTION, STRATEGY, SURVIVAL, RPG, SANDBOX, PLATFORMER.");
                        userInput = scan.nextLine(); 
                        try {
                            Genre genre = Genre.valueOf(userInput);
                            found = true;
                            library.listByGenre(genre);
                        } catch (IllegalArgumentException e) {
                            //No matching enum found
                            System.out.println("Invalid. Please try again.");
                        }
                    }
                    break;

                case "4": //List Games by Age Ratings
                    found = false;
                    while (!found) {
                        System.out.println("\n" + "Please input an ERSB Rating in all caps.(Choices: E, E10, T, M, AO, RP)");
                        userInput = scan.nextLine();
                        try {
                            AgeRating ageRating = AgeRating.valueOf(userInput);
                            found = true;
                            library.listByAgeRatings(ageRating);
                        } catch (IllegalArgumentException e) {
                            //No matching enum found
                            System.out.println("Invalid. Please try again.");
                        }
                    }
                    break;

                case "5": //List Games by Platform
                    found = false;
                    while (!found) {
                        System.out.println("\n" + "Please input a platform in all caps (Choices: PC, MOBILE, CONSOLE)");
                        userInput = scan.nextLine();
                        try {
                            Platform platform = Platform.valueOf(userInput);
                            found = false;
                            library.listByPlatform(platform);
                        } catch (IllegalArgumentException e) {
                            //No matching enum found
                            System.out.println("Invalid. Please try again.");
                        }
                    }
                    break;

                case "6": //List Games by User Ratings
                    break;

                case "7": //Start Game Session
                    System.out.println("\n" + "Please input a game title:");
                    String title = scan.nextLine();
                    System.out.println("Please input player name:");
                    String player = scan.nextLine();
                    library.startGameSession(title, player);
                    break;
                    
                case "8": //End Game Session
                    library.stopGameSession();
                    break;

                case "9": //Print Session Log
                    library.printSessionLog();
                    break;

                case "0": //Quit Program
                    quit = true;
                    break;

                default: //Unrecognized Command
                    System.out.println("\n" + "Command not recognized. Please input a number.");
                    break;
            }
        }
    }

    public static void printMenu() {
        //Main Menu for Loop
        System.out.println("======================" + "\n" +
            "1 - See Game Library." + "\n" +
            "2 - List All Games." + "\n" +
            "3 - See Games by Genre." + "\n" +
            "4 - See Games by Age Rating." + "\n" +
            "5 - See Games by Platform." + "\n" +
            "6 - See Games by Ratings." + "\n" +
            "7 - Start Game Session." + "\n" +
            "8 - End Game Session." + "\n" +
            "9 - Print Session Log." + "\n" +
            "0 - Quit" + "\n" +
            "======================" + "\n" );

        //Print ID / Index per each Game - and have user use index for actions
        //Thinking of breaking "filters" into its own thing like List Games by Filter
        //Thinking of putting sessions into its own section, to leave room for "Print Game Details"
    } 
}