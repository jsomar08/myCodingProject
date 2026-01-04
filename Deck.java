import java.util.ArrayList;
import java.util.Random;
 
    class Deck {

    private ArrayList<Card> deck;     
    private ArrayList<Card> discard;  

    /**
     * Represents a standard deck of 52 playing cards
     */
    public Deck() {

        deck = new ArrayList<>();
        discard = new ArrayList<>();

        String[] suits = {"Hearts", "Spades", "Clubs", "Diamonds"};
        String[] values = {"2","3","4","5","6","7","8","9","10","J","Q","K","A"};

        for (String suit : suits) {
            for (String value : values) {
                deck.add(new Card(suit, value));
            }
        }
    }



    // shuffle card method

    /** Randomly shuffles the deck by generating non-repeating indices
     * 
     */
    public void shuffle() {
    ArrayList<Card> deckTwo = new ArrayList<>();     
    ArrayList<Integer> uniqueNums = new ArrayList<>(); 
    Random random = new Random();

    // while the size of the shuffle pile is the same as the deck pile
    while (deckTwo.size() < deck.size()) {
        // pick a random num from 0 - 52 noninclusive
        int randomInt = random.nextInt(52);

        // check if num is alr in num array
        // if is then ignore
        if (!uniqueNums.contains(randomInt)) {

            // if not add to arraylist
            uniqueNums.add(randomInt);

            // get card in the deck array list
            Card c = deck.get(randomInt);

            // add to shuffle
            deckTwo.add(c);
        }
    }

    // replace original deck with shuffled deck
    deck = deckTwo;
}

    

    /** Deal the cards, if there are no more cards in the deck throws an exception
     * @return returns the top card
     */
    public Card dealCard() {

        if (deck.size() == 0)  {
         throw new IllegalArgumentException("There are no more cards in the deck");
        }
        return deck.remove(deck.size() - 1);
    }

    // discard pile
    /** Add any card that was discarded to the discard pile
     * @param c
     */
    public void discardCard(Card c) {
        discard.add(c);
    }

    public static void main(String[] args) {
    Deck d = new Deck();

    // Test shuffle()
    System.out.println("Deck before shuffle:");
    for (Card c : d.deck) {
        System.out.print(c + " ");
    }
    System.out.println("\n--- Shuffling deck ---");
    d.shuffle();
    System.out.println("Deck after shuffle:");
    for (Card c : d.deck) {
        System.out.print(c + " ");
    }
    System.out.println("\n");

    // Test dealCard()
    System.out.println("--- Dealing top 5 cards ---");
    for (int i = 0; i < 5; i++) {
        Card dealt = d.dealCard();
        System.out.println("Dealt card: " + dealt);
    }

    // Test discardCard()
    Card testDiscard = d.dealCard();
    System.out.println("Discarding card: " + testDiscard);
    d.discardCard(testDiscard);
    System.out.println("Discard pile size: " + d.discard.size());

    
    // Test exception when deck is empty
    try {
        Deck smallDeck = new Deck();
        // remove all cards
        while (true) {
            smallDeck.dealCard();
        }
    } catch (IllegalArgumentException e) {
        System.out.println("Caught exception correctly: " + e.getMessage());
    }
}



}

 


