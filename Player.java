import java.util.ArrayList;

class Player {

    private String name;
    private ArrayList<Card> hand;
    private ArrayList<Card> discard;

    /**
     * Constructs a Player with a given name and initializes an empty hand and discard pile
     * @param name the name of the player
     */
    public Player(String name) {
        this.name = name;
        this.hand = new ArrayList<>();
        this.discard = new ArrayList<>();
    }

    /**
     * Draws a card from the given deck and adds it to the player's hand if the hand has fewer than 5 cards.
     * @param deck the deck to draw a card from
     */
    public void drawCard(Deck deck) {
        if (hand.size() < 5) {
            Card c = deck.dealCard();
            hand.add(c);
        }
    }

    /**
     * Moves all cards from the player's hand to the discard pile and clears the hand
     */
    public void discardPile() {
        discard.addAll(hand);
        hand.clear();
    }

    /**
     * Discards a specific card from the player's hand to the discard pile.
     * @param c the card to discard
     */
    public void discardCard(Card c) {
        if (hand.remove(c)) {
            discard.add(c);
        }
    }

    /**
     * Removes a card from the hand at a specific index and adds it to the discard pile
     * @param index the index of the card to remove
     */
    public void removeCardAt(int index) {
        if (index >= 0 && index < hand.size()) {
            Card c = hand.remove(index);
            discard.add(c);
        }
    }

    /**
     * Returns the name of the player.
     * @return the player's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the player's current hand.
     * @return an ArrayList of Card objects representing the hand
     */
    public ArrayList<Card> getHand() {
        return hand;
    }

    /**
     * Prints the player's hand in ASCII art format.
     * Displays card value and suit for each card in the hand.
     */
    public void showHand() {
        System.out.println(name + "'s Hand:");

        if (hand.size() == 0) {
            System.out.println("No cards.");
            return;
        }

        String line1 = "";
        String line2 = "";
        String line3 = "";
        String line4 = "";
        String line5 = "";

        for (Card card : hand) {

            String suit = "";
            String s = card.getSuit();

            if (s.equals("Spades")) {
                suit = "♠";
            } else if (s.equals("Hearts")) {
                suit = "♥";
            } else if (s.equals("Clubs")) {
                suit = "♣";
            } else if (s.equals("Diamonds")) {
                suit = "♦";
            }

            String v = card.getValue();

            String leftV;
            String rightV;

            if (v.equals("10")) {
                leftV = "10";
                rightV = "10";
            } else {
                leftV = v + " ";
                rightV = " " + v;
            }

            line1 += "------- ";
            line2 += "|" + leftV + "   | ";
            line3 += "|  " + suit + "  | ";
            line4 += "|   " + rightV + "| ";
            line5 += "------- ";
        }

        System.out.println(line1);
        System.out.println(line2);
        System.out.println(line3);
        System.out.println(line4);
        System.out.println(line5);
    }

    public static void main(String[] args) {
        Player p = new Player("Omar");

        // Test getName()
        System.out.println("Player name: " + p.getName()); // should print Omar

        // Test getHand() when empty
        System.out.println("Initial hand: " + p.getHand()); // should print []

        // Add a card manually for testing
        Card c = new Card("Hearts", "A");
        p.getHand().add(c);

        // Test getHand() after adding a card
        System.out.println("Hand after adding a card: " + p.getHand()); // should show [A Hearts]
    }
}
