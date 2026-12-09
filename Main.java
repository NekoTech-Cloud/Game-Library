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

                case "3": //Get Game Details by ID.
                    while (true) {
                        int gameId = validateInt(scan, "\n" + "Please input a game ID." + "\n");
                        try {
                            library.getGameDetails(gameId);
                            break;
                        } catch (IndexOutOfBoundsException e) {
                            //Invalid number
                            System.out.println("Invalid ID. Please try again.");
                        }
                    }
                    break;

                case "4": //Rate Game
                    library.listAllGames();
                    while(true) {
                        int gameId = validateInt(scan, "\n" + "Please input the ID of the game you wish to rate.");
                        try {
                            library.getGameDetails(gameId);
                            
                            System.out.println("\n" + "Please input your name.");
                            String player = scan.nextLine();
                            
                            int rating = validateIntInRange(scan, "\n" + "Please input the rating (1-5).", 1, 5);
                            library.findGame(gameId).addRating(player, rating);
                            break;
                        } catch (IndexOutOfBoundsException e) {
                            //Invalid number
                            System.out.println("Invalid ID. Please try again.");
                        } 
                    }
                    break;

                case "5": //List Games by Genre
                    library.listByGenre(validateGenre(scan, "\n" + "Please input a genre." +
                                                            "\n" + "Choices: ADVENTURE, HORROR, ACTION, STRATEGY, SURVIVAL, RPG, SANDBOX, PLATFORMER."));
                    break;

                case "6": //List Games by ERSB Rating.
                    library.listByAgeRatings(validateAgeRating(scan, "\n" + "Please input an ESRB Rating in all caps.(Choices: E, E10, T, M, AO, RP)"));
                    break;

                case "7": //List Games by Platform
                    library.listByPlatform(validatePlatform(scan, "\n" + "Please input a platform in all caps (Choices: PC, MOBILE, CONSOLE)"));
                    break; 
                    
                case "8": //See Games by User Ratings.
                    library.listByRating(validateIntInRange(scan, "\n" + "Please input a rating within the range (1 - 5)", 1, 5)); 
                    break;

                case "9": //Start Game Session
                    while(true) {
                        try {
                            int gameId = validateInt(scan, "\n" + "Please input a game ID." + "\n");
                            library.getGameDetails(gameId);
                            
                            System.out.println("\n" + "Please input player name:");
                            String player = scan.nextLine();
                            
                            library.startGameSession(gameId, player);
                            break;
                        } catch (IndexOutOfBoundsException e) {
                            //Invalid number
                            System.out.println("Invalid ID. Please try again.");
                        }
                    }
                    break;
                    
                case "10": //End Game Session
                    library.stopGameSession();
                    break;
                    
                case "11": //Print Session Log
                    library.printSessionLog();
                    break;
                    
                case "12": //Add Game
                    String title = validateTitle(scan, library);
                    Genre genre = validateGenre(scan, "\n" + "Please input a genre." +
                                                      "\n" + "Choices: ADVENTURE, HORROR, ACTION, STRATEGY, SURVIVAL, RPG, SANDBOX, PLATFORMER.");
                    AgeRating ageRating = validateAgeRating(scan, "\n" + "Please input an ESRB Rating in all caps.(Choices: E, E10, T, M, AO, RP)");
                    int size = validateIntInRange(scan, "\n" + "How many platforms is your game on out of the following: PC, MOBILE, CONSOLE?", 1, 3);
                    Platform[] platforms = new Platform[size];
                    for (int i = 0; i < size; i++) {
                        platforms[i] = validatePlatform(scan, "\n" + "Please input a platform (Choices: PC, MOBILE, CONSOLE).");
                    }
                    library.addGame(new Game(title, ageRating, platforms, genre));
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
    
    //Helper Methods
    
    private static void printMenu() {
        //Main Menu for Loop
        System.out.println("======================" + "\n" +
            "1 - See Game Library." + "\n" +
            "2 - List All Games." + "\n" +
            "3 - See Game Details by ID." + "\n" +
            "4 - Rate a Game" + "\n" +
            "5 - See Games by Genre." + "\n" +
            "6 - See Games by Age Rating." + "\n" +
            "7 - See Games by Platform." + "\n" +
            "8 - See Games by Ratings." + "\n" + 
            "9 - Start Game Session." + "\n" +
            "10 - End Game Session." + "\n" +
            "11 - Print Session Log." + "\n" +
            "12 - Add Game." + "\n" +
            "0 - Quit" + "\n" +
            "======================" + "\n" );
    }
    
    private static int validateInt(Scanner scan, String outputString) {
        while (true) {
            System.out.println(outputString);
            String userInput = scan.nextLine();
            try {
                return Integer.parseInt(userInput);
            } catch (NumberFormatException e) {
                //Invalid input
                System.out.println("Invalid. Please input a number.");
            }
        }
    }
    
    private static Genre validateGenre(Scanner scan, String outputString) {
        while (true) {
            System.out.println(outputString);
            String userInput = scan.nextLine();
            userInput = userInput.toUpperCase().trim();
            try {
                return Genre.valueOf(userInput);
            } catch (IllegalArgumentException e) {
                //No matching enum found
                System.out.println("Invalid. Please try again.");
            }
        }
    }
    
    private static AgeRating validateAgeRating(Scanner scan, String outputString) {
        while (true) {
            System.out.println(outputString);
            String userInput = scan.nextLine(); 
            userInput = userInput.toUpperCase().trim();
            try {
                return AgeRating.valueOf(userInput);
            } catch (IllegalArgumentException e) {
                //No matching enum found
                System.out.println("Invalid. Please try again.");
            }
        }
    }
    
    private static Platform validatePlatform(Scanner scan, String outputString) {
        while (true) {
            System.out.println(outputString);
            String userInput = scan.nextLine();
            userInput = userInput.toUpperCase().trim();
            try {
                return Platform.valueOf(userInput);
            } catch (IllegalArgumentException e) {
                //No matching enum found
                System.out.println("Invalid. Please try again.");
            }
        }
    }
    
    private static int validateIntInRange(Scanner scan, String outputString, int min, int max) {
        while (true) {
            int value = validateInt(scan, outputString);
            if (value < min || value > max) {
                System.out.println("Please input a number within the range.");
            } else {
                return value;
            }
        }
    }
    
    private static String validateTitle(Scanner scan, GameLibrary library) {
        while (true) {
            System.out.println("Please input a game title");
            String title = scan.nextLine().trim();
            if (title.isEmpty()) {
                System.out.println("Title cannot be empty. Please try again.");
            } else if (library.findGame(title) != null) {
                System.out.println("Game already exists. Please try again.");
            } else {
                return title;
            }
        }
    }
}