import java.util.ArrayList;
import java.util.Scanner;

public class GameLogic {

    private ArrayList<Player> players;
    private Deck deck;
    private int pot;

    public GameLogic(ArrayList<Player> players, Deck deck) {
        this.players = players;
        this.deck = deck;
        this.pot = 0;
    }

    // Main game loop
    /** Starts the game
     * continues the game until only one or no player remains
     */
    public void startGame() {
        Scanner sc = new Scanner(System.in);

        while (players.size() > 1) {
            startRound(sc);

            // Reset deck for next round
            deck = new Deck();
            deck.shuffle();

            System.out.println("Players remaining: " + players.size());
            for (Player p : players) {
                System.out.println("- " + p.getName());
            }
            System.out.println();
        }

        if (players.size() == 1) {
            System.out.println(players.get(0).getName() + " wins the game!");
        } else {
            System.out.println("No players left, Game over");
        }
    }

    // One round
    /** The logic that happens in a single round 
     * @param sc Scanner to get user input
     */
    private void startRound(Scanner sc) {
        System.out.println("--- New Round ---");

        // Deal 5 cards to each player
        for (Player p : players) {
            while (p.getHand().size() < 5) {
                p.drawCard(deck);
            }
        }

        // Show all hands
        for (Player p : players) {
            p.showHand();
            System.out.println();
        }

        // Everyone puts 10 in the pot
        pot = players.size() * 10;
        System.out.println("Each player puts 10 into the pot. Total pot: " + pot + "\n");

        // Track who folded this round
        ArrayList<Player> foldedPlayers = new ArrayList<>();

        // Betting round
        int currentBet = 10;
        for (Player p : players) {
            boolean validAction = false;
            while (!validAction) {
                System.out.println(p.getName() + ", your turn.");
                System.out.println("Current pot: " + pot);
                System.out.print("Choose action (bet/call/fold): ");
                String action = sc.nextLine().toLowerCase();

                if (action.equals("fold")) {
                    System.out.println(p.getName() + " folds.\n");
                    foldedPlayers.add(p);
                    validAction = true;
                } else if (action.equals("call")) {
                    System.out.println(p.getName() + " calls the current bet of " + currentBet + "\n");
                    pot += currentBet;
                    validAction = true;
                } else if (action.equals("bet")) {
                    System.out.print("Enter your bet (≥ " + currentBet + "): ");
                    try {
                        int amount = Integer.parseInt(sc.nextLine());
                        if (amount < currentBet) {
                            System.out.println("Bet too low. Try again.\n");
                        } else {
                            currentBet = amount;
                            pot += amount;
                            System.out.println(p.getName() + " bets " + amount + ". Pot is now " + pot + "\n");
                            validAction = true;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid number. Try again.\n");
                    }
                } else {
                    System.out.println("Invalid action. Try again.\n");
                }
            }
        }

        // Card replacement (only for players who didn't fold)
        for (Player p : players) {
            if (foldedPlayers.contains(p)) {
                continue; // skip folded players
            }

            boolean validCount = false;
            int replaceCount = 0;
            while (!validCount) {
                System.out.println(p.getName() + ", you can replace 1-5 cards.");
                p.showHand();
                System.out.print("How many cards to replace? ");
                try {
                    replaceCount = Integer.parseInt(sc.nextLine());
                    if (replaceCount >= 1 && replaceCount <= 5) {
                        validCount = true;
                    } else {
                        System.out.println("Enter a number from 1 to 5.\n");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Enter a number.\n");
                }
            }

            // Create a new list for positions to replace
            ArrayList<Integer> positionsToReplace = new ArrayList<>();
            boolean validPositions = false;

            while (!validPositions) {
                System.out.print("Enter positions to replace (e.g., 1 3 5): ");
                String[] positions = sc.nextLine().split(" ");
                positionsToReplace = new ArrayList<>(); // new list each time
                boolean allValid = true;

                if (positions.length != replaceCount) {
                    System.out.println("You need to enter exactly " + replaceCount + " positions.");
                    allValid = false;
                } else {
                    for (String posStr : positions) {
                        try {
                            int pos = Integer.parseInt(posStr) - 1;
                            if (pos < 0 || pos >= 5) {
                                System.out.println("Invalid position: " + (pos + 1));
                                allValid = false;
                                break;
                            } else if (positionsToReplace.contains(pos)) {
                                System.out.println("Duplicate position: " + (pos + 1));
                                allValid = false;
                                break;
                            } else {
                                positionsToReplace.add(pos);
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid input: " + posStr);
                            allValid = false;
                            break;
                        }
                    }
                }

                if (allValid) {
                    validPositions = true;
                }
            }

            // Replace the cards
            for (int pos : positionsToReplace) {
                Card oldCard = p.getHand().get(pos);
                deck.discardCard(oldCard);
                Card newCard = deck.dealCard();
                p.getHand().set(pos, newCard);
            }

            System.out.println("New hand:");
            p.showHand();
            System.out.println();
        }

        System.out.println("Round complete. Total pot: " + pot + "\n");

        // Discard all hands for next round
        for (Player p : players) {
            p.discardPile();
        }

        // Remove folded players from the game permanently
        players.removeAll(foldedPlayers);
        if (foldedPlayers.size() > 0) {
            System.out.println("Players eliminated this round:");
            for (Player p : foldedPlayers) {
                System.out.println("- " + p.getName());
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Player> players = new ArrayList<>();

        int num = 0;
        boolean validNum = false;
        while (!validNum) {
            System.out.print("Enter number of players (2-10): ");
            try {
                num = Integer.parseInt(sc.nextLine());
                if (num >= 2 && num <= 10){
                    validNum = true;
                }
            } catch (NumberFormatException e) {
                
            }
        }

        for (int i = 1; i <= num; i++) {
            System.out.print("Enter name for player " + i + ": ");
            String name = sc.nextLine();
            players.add(new Player(name));
        }

        Deck deck = new Deck();
        deck.shuffle();

        GameLogic game = new GameLogic(players, deck);
        game.startGame();
    }
}
