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
                        System.out.println("\n" + "Please input a game ID." + "\n");
                        userInput = scan.nextLine();
                        try {
                            int gameId = Integer.parseInt(userInput);
                            library.getGameDetails(gameId);
                            break;
                        } catch (IndexOutOfBoundsException e) {
                            //Invalid number
                            System.out.println("Invalid ID. Please try again.");
                        } catch (NumberFormatException e) {
                            //Invalid input
                             System.out.println("Invalid. Please input a number.");
                        }
                    }
                    break;

                case "4": //Rate Game
                    library.listAllGames();
                    while(true) {
                        System.out.println("\n" + "Please input the ID of the game you wish to rate.");
                        userInput = scan.nextLine();
                        try {
                            int gameId = Integer.parseInt(userInput);
                            library.getGameDetails(gameId);
                            System.out.println("\n" + "Please input your name.");
                            String player = scan.nextLine();
                            while (true) {
                                System.out.println("\n" + "Please input the rating (1-5).");
                                try {
                                    userInput = scan.nextLine();
                                    int rating = Integer.parseInt(userInput);
                                    if (rating < 1 || rating > 5) {
                                        System.out.println("Please input a number within the range.");
                                    } else {
                                        library.findGame(gameId).addRating(player, rating);
                                        break;
                                    }
                                } catch (IndexOutOfBoundsException e) {
                                    //Invalid number
                                    System.out.println("Invalid ID. Please try again.");
                                } catch (NumberFormatException e) {
                                    //Invalid input
                                     System.out.println("Invalid. Please input a number.");
                                }
                            } 
                            break;
                        } catch (IndexOutOfBoundsException e) {
                            //Invalid number
                            System.out.println("Invalid ID. Please try again.");
                        } catch (NumberFormatException e) {
                            //Invalid input
                             System.out.println("Invalid. Please input a number.");
                        } 
                        break;
                    }
                    break;

                case "5": //List Games by Genre
                    while (true) {
                        System.out.println("\n" + "Please input a genre in all caps." +
                                           "\n" + "Choices: ADVENTURE, HORROR, ACTION, STRATEGY, SURVIVAL, RPG, SANDBOX, PLATFORMER.");
                        userInput = scan.nextLine(); 
                        try {
                            Genre genre = Genre.valueOf(userInput);
                            library.listByGenre(genre);
                            break;
                        } catch (IllegalArgumentException e) {
                            //No matching enum found
                            System.out.println("Invalid. Please try again.");
                        }
                    }
                    break;

                case "6": //List Games by ERSB Rating.
                    while (true) {
                        System.out.println("\n" + "Please input an ERSB Rating in all caps.(Choices: E, E10, T, M, AO, RP)");
                        userInput = scan.nextLine();
                        try {
                            AgeRating ageRating = AgeRating.valueOf(userInput);
                            library.listByAgeRatings(ageRating);
                            break;
                        } catch (IllegalArgumentException e) {
                            //No matching enum found
                            System.out.println("Invalid. Please try again.");
                        }
                    }
                    break;

                case "7": //List Games by Platform
                    while (true) {
                        System.out.println("\n" + "Please input a platform in all caps (Choices: PC, MOBILE, CONSOLE)");
                        userInput = scan.nextLine();
                        try {
                            Platform platform = Platform.valueOf(userInput);
                            library.listByPlatform(platform);
                            break;
                        } catch (IllegalArgumentException e) {
                            //No matching enum found
                            System.out.println("Invalid. Please try again.");
                        }
                    }
                    break; 
                    
                case "8": //See Games by User Ratings.
                    while (true) {
                        System.out.println("\n" + "Please input a rating within the range (1 - 5)");
                        userInput = scan.nextLine();
                        try {
                            int rating = Integer.parseInt(userInput);
                            if (rating < 1 || rating > 5) {
                                System.out.println("Please input a number within the range.");
                            } else {
                                library.listByRating(rating);
                                break;
                            }
                        } catch (IndexOutOfBoundsException e) {
                            //Invalid number
                            System.out.println("Invalid ID. Please try again.");
                        } catch (NumberFormatException e) {
                            //Invalid input
                             System.out.println("Invalid. Please input a number.");
                        }
                    }
                    break;

                case "9": //Start Game Session
                    System.out.println("\n" + "Please input a game title:");
                    String title = scan.nextLine();
                    System.out.println("Please input player name:");
                    String player = scan.nextLine();
                    library.startGameSession(title, player);
                    break;
                    
                case "10": //End Game Session
                    library.stopGameSession();
                    break;
                    
                case "11": //Print Session Log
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
            "3 - See Game Details by ID." + "\n" +
            "4 - Rate a Game" + "\n" +
            "5 - See Games by Genre." + "\n" +
            "6 - See Games by Age Rating." + "\n" +
            "7 - See Games by Platform." + "\n" +
            "8 - See Games by Ratings." + "\n" + 
            "9 - Start Game Session." + "\n" +
            "10 - End Game Session." + "\n" +
            "11 - Print Session Log." + "\n" +
            "0 - Quit" + "\n" +
            "======================" + "\n" );

        //Print ID / Index per each Game - and have user use index for actions
        //Thinking of breaking "filters" into its own thing like List Games by Filter
        //Thinking of putting sessions into its own section, to leave room for "Print Game Details"
    }
}