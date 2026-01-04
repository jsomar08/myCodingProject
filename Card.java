import java.util.Arrays;

class Card {
    private String suit;
    private String value;
    private int numericalValue;

    Card(String suit, String value) throws IllegalArgumentException {
        if (!(suit.toLowerCase().matches("hearts|spades|clubs|diamonds"))) {
            throw new IllegalArgumentException("Suit not valid");
        }
        if (!(value.matches("[2-9]|10|[JQKA]"))) {
            throw new IllegalArgumentException("Value not valid");
        }

        this.suit = suit;
        this.value = value;

        if (value.matches("[2-9]|10")) {
            numericalValue = Integer.valueOf(value);
        } else if (value.equals("J")) {
            numericalValue = 11;
        } else if (value.equals("Q")) {
            numericalValue = 12;
        } else if (value.equals("K")) {
            numericalValue = 13;
        } else if (value.equals("A")) {
            numericalValue = 14;
        }
    }

    /**
     * Returns the suit of the card
     * @return suit as a string
     */
    public String getSuit() {
        return suit;
    }

    /**
     * Returns the value of the card
     * @return value as a string
     */
    public String getValue() {
        return value;
    }

    /**
     * Returns the numerical value of the card.
     * @return numerical value as an int
     */
    public int getNumericalValue() {
        return numericalValue;
    }

    /**
     * Checks if this card is equal to another card.
     * @param other object to compare
     * @return true if both suit and value match
     */
    @Override
    public boolean equals(Object other) {
        if (other.getClass().equals(getClass())) {
            Card copy = (Card) other;
            return copy.suit.equals(suit) && copy.value.equals(value);
        }
        return false;
    }

    /**
     * Returns a string representation of the card.
     * @return value + suit
     */
    @Override
    public String toString() {
        return value + " " + suit;
    }

    /**
     * Checks if an array of cards contains a specific card
     * @param card the card to check
     * @param cards array of cards
     * @return true if the card is in the array
     */
    static boolean contains(Card card, Card[] cards) {
        for (Card c : cards) {
            if (c.equals(card)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Sorts an array of cards by numerical value using bubble sort
     * @param cards array of cards to sort
     */
    static void sort(Card[] cards) {
        for (int i = 0; i < cards.length - 1; i++) {
            for (int j = 0; j < cards.length - 1 - i; j++) {
                Card current = cards[j];
                Card next = cards[j + 1];
                if (next.numericalValue < current.numericalValue) {
                    Card temp = current;
                    cards[j] = next;
                    cards[j + 1] = temp;
                }
            }
        }
    }

    /**
     * Compares two arrays of cards to see if same
     * @param cards1 first array of cards
     * @param cards2 second array of cards
     * @return true if arrays contain the same cards
     */
    static boolean equals(Card[] cards1, Card[] cards2) {
        sort(cards1);
        sort(cards2);
        return Arrays.equals(cards1, cards2);
    }

    /**
     * Main method to test Card functionality.
     * Demonstrates sorting and equality checks.
     */
    public static void main(String[] args) {
        Card[] cards = new Card[5];
        cards[0] = new Card("Hearts", "4");
        cards[1] = new Card("Spades", "J");
        cards[2] = new Card("Clubs", "3");
        cards[3] = new Card("Hearts", "10");
        cards[4] = new Card("Clubs", "4");

        Card[] cards2 = new Card[5];
        cards2[0] = new Card("Hearts", "4");
        cards2[1] = new Card("Spades", "J");
        cards2[2] = new Card("Clubs", "3");
        cards2[3] = new Card("Hearts", "10");
        cards2[4] = new Card("Clubs", "4");

        System.out.println("Are the two card arrays equal? " + equals(cards, cards2));
    }
}
