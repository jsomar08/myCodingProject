import java.util.Arrays;

class PokerStarterTwo {

    private Card[] hand;

    public PokerStarterTwo(Card[] hand) {
        this.hand = hand;
    }


    // ROYAL FLUSH

    /** Checks to see if the cards match a royal flush
     * @return true or false
     */
    boolean royalFlush() {

        // Check same suit
        for (int i = 1; i < 5; i++) {
            if (!hand[i].getSuit().equals(hand[0].getSuit())) {
                return false;
            }
        }

        boolean ten = false, j = false, q = false, k = false, a = false;

        for (Card c : hand) {
            if (c.getNumericalValue() == 10) {
                ten = true;
            }
            if (c.getNumericalValue() == 11) {
                j = true;
            }
            if (c.getNumericalValue() == 12) {
                q = true;
            }
            if (c.getNumericalValue() == 13) {
                k = true;
            }
            if (c.getNumericalValue() == 14) {
                a = true;
            }
        }

        return ten && j && q && k && a;
    }


    // STRAIGHT FLUSH

    /** Checks to see if a hand with five cards is in sequential rank, all of the same suit
     * @return true or false
     */
    boolean straightFlush() {

        for (int i = 1; i < 5; i++) {
            if (!hand[i].getSuit().equals(hand[0].getSuit())) {
                return false;
            }
        }

        int[] arr = new int[5];
        for (int i = 0; i < 5; i++) {
            arr[i] = hand[i].getNumericalValue();
        }

        Arrays.sort(arr);

        for (int i = 0; i < 4; i++) {
            if (arr[i] + 1 != arr[i + 1]) {
                return false;
            }
        }

        return true;
    }


    // FOUR OF A KIND

    /** Checks to see if four of the same rank are in the hand
     * @return true or false
     */
    boolean fourKind() {

        for (int i = 0; i < 5; i++) {
            int count = 0;

            for (int j = 0; j < 5; j++) {
                if (hand[i].getNumericalValue() == hand[j].getNumericalValue()) {
                    count++;
                }
            }

            if (count == 4) {
                return true;
            }
        }

        return false;
    }


    // FULL HOUSE

    /** Checks to see if in a hand three cards have the same number or face and if a pair have as well
     * @return true or false
     */
    boolean fullHouse() {

        boolean three = false;
        boolean two = false;

        for (int i = 0; i < 5; i++) {
            int count = 0;

            for (int j = 0; j < 5; j++) {
                if (hand[i].getNumericalValue() == hand[j].getNumericalValue()) {
                    count++;
                }
            }

            if (count == 3) {
                three = true;
            }

            if (count == 2) {
                two = true;
            }
        }

        return three && two;
    }


    // FLUSH

    /** Checks to see if the cards are in the same suit but not necessarily in the same rank
     * @return true or false
     */
    boolean flush() {

        for (int i = 1; i < 5; i++) {
            if (!hand[i].getSuit().equals(hand[0].getSuit())) {
                return false;
            }
        }

        return true;
    }


    // STRAIGHT

    /** Checks to see if the cards dealt are Straight
     * @return true or false
     */ 
    boolean straight() {

        int[] arr = new int[5];

        for (int i = 0; i < 5; i++) {
            arr[i] = hand[i].getNumericalValue();
        }

        Arrays.sort(arr);

        for (int i = 0; i < 4; i++) {
            if (arr[i] + 1 != arr[i + 1]) {
                return false;
            }
        }

        return true;
    }


    // THREE OF A KIND

    /** Checks to find three of a kind
     * @return true or false
     */
    boolean threeKind() {

        for (int i = 0; i < 5; i++) {
            int count = 0;

            for (int j = 0; j < 5; j++) {
                if (hand[i].getNumericalValue() == hand[j].getNumericalValue()) {
                    count++;
                }
            }

            if (count == 3) {
                return true;
            }
        }

        return false;
    }


    // TWO PAIR

    /** checks to see if ther are two pairs
     * @return true or false
     */
    boolean twoPair() {

        int pairs = 0;

        for (int i = 0; i < 5; i++) {
            int count = 0;

            for (int j = 0; j < 5; j++) {
                if (hand[i].getNumericalValue() == hand[j].getNumericalValue()) {
                    count++;
                }
            }

            if (count == 2) {
                pairs++;
            }
        }

        return pairs == 4;
    }


    // ONE PAIR

    /** Checks to see if there is a pair
     * @return true or false
     */
    boolean onePair() {

        int pairs = 0;

        for (int i = 0; i < 5; i++) {

            int count = 0;

            for (int j = 0; j < 5; j++) {
                if (hand[i].getNumericalValue() == hand[j].getNumericalValue()) {
                    count++;
                }
            }

            if (count == 2) {
                pairs++;
            }
        }

        return pairs == 2;
    }


    // HIGH CARD

    /** If all other methods return false. The cards the player are a high card
     * @return
     */
    boolean highCard() {

        if (onePair()) {
            return false;
        }

        if (twoPair()) {
            return false;
        }

        if (threeKind()) {
            return false;
        }

        if (straight()) {
            return false;
        }

        if (flush()) {
            return false;
        }

        if (fullHouse()) {
            return false;
        }

        if (fourKind()) {
            return false;
        }

        if (straightFlush()) {
            return false;
        }

        if (royalFlush()) {
            return false;
        }

        return true;
    }

    public static void main(String[] args) {
        
        // Test Royal Flush
        Card[] royalFlushCards = new Card[5];
        royalFlushCards[0] = new Card("Hearts", "10");
        royalFlushCards[1] = new Card("Hearts", "J");
        royalFlushCards[2] = new Card("Hearts", "Q");
        royalFlushCards[3] = new Card("Hearts", "K");
        royalFlushCards[4] = new Card("Hearts", "A");
        PokerStarterTwo royal = new PokerStarterTwo(royalFlushCards);
        System.out.println("Royal Flush test: " + royal.royalFlush());

        // Test Straight Flush
        Card[] straightFlushCards = new Card[5];
        straightFlushCards[0] = new Card("Spades", "5");
        straightFlushCards[1] = new Card("Spades", "6");
        straightFlushCards[2] = new Card("Spades", "7");
        straightFlushCards[3] = new Card("Spades", "8");
        straightFlushCards[4] = new Card("Spades", "9");
        PokerStarterTwo straightF = new PokerStarterTwo(straightFlushCards);
        System.out.println("Straight Flush test: " + straightF.straightFlush());

        // Test Four of a Kind
        Card[] fourKindCards = new Card[5];
        fourKindCards[0] = new Card("Hearts", "7");
        fourKindCards[1] = new Card("Spades", "7");
        fourKindCards[2] = new Card("Clubs", "7");
        fourKindCards[3] = new Card("Diamonds", "7");
        fourKindCards[4] = new Card("Hearts", "2");
        PokerStarterTwo fourK = new PokerStarterTwo(fourKindCards);
        System.out.println("Four of a Kind test: " + fourK.fourKind());

        // Test Full House
        Card[] fullHouseCards = new Card[5];
        fullHouseCards[0] = new Card("Hearts", "K");
        fullHouseCards[1] = new Card("Spades", "K");
        fullHouseCards[2] = new Card("Clubs", "K");
        fullHouseCards[3] = new Card("Diamonds", "3");
        fullHouseCards[4] = new Card("Hearts", "3");
        PokerStarterTwo fullH = new PokerStarterTwo(fullHouseCards);
        System.out.println("Full House test: " + fullH.fullHouse());

        // Test Flush
        Card[] flushCards = new Card[5];
        flushCards[0] = new Card("Diamonds", "2");
        flushCards[1] = new Card("Diamonds", "5");
        flushCards[2] = new Card("Diamonds", "9");
        flushCards[3] = new Card("Diamonds", "J");
        flushCards[4] = new Card("Diamonds", "K");
        PokerStarterTwo flushTest = new PokerStarterTwo(flushCards);
        System.out.println("Flush test: " + flushTest.flush());

        // Test Straight
        Card[] straightCards = new Card[5];
        straightCards[0] = new Card("Hearts", "4");
        straightCards[1] = new Card("Spades", "5");
        straightCards[2] = new Card("Clubs", "6");
        straightCards[3] = new Card("Diamonds", "7");
        straightCards[4] = new Card("Hearts", "8");
        PokerStarterTwo straightTest = new PokerStarterTwo(straightCards);
        System.out.println("Straight test: " + straightTest.straight());

        // Test Three of a Kind
        Card[] threeKindCards = new Card[5];
        threeKindCards[0] = new Card("Hearts", "9");
        threeKindCards[1] = new Card("Spades", "9");
        threeKindCards[2] = new Card("Clubs", "9");
        threeKindCards[3] = new Card("Diamonds", "4");
        threeKindCards[4] = new Card("Hearts", "2");
        PokerStarterTwo threeK = new PokerStarterTwo(threeKindCards);
        System.out.println("Three of a Kind test: " + threeK.threeKind());

        // Test Two Pair
        Card[] twoPairCards = new Card[5];
        twoPairCards[0] = new Card("Hearts", "J");
        twoPairCards[1] = new Card("Spades", "J");
        twoPairCards[2] = new Card("Clubs", "5");
        twoPairCards[3] = new Card("Diamonds", "5");
        twoPairCards[4] = new Card("Hearts", "2");
        PokerStarterTwo twoP = new PokerStarterTwo(twoPairCards);
        System.out.println("Two Pair test: " + twoP.twoPair());

        // Test One Pair
        Card[] onePairCards = new Card[5];
        onePairCards[0] = new Card("Hearts", "Q");
        onePairCards[1] = new Card("Spades", "Q");
        onePairCards[2] = new Card("Clubs", "3");
        onePairCards[3] = new Card("Diamonds", "7");
        onePairCards[4] = new Card("Hearts", "9");
        PokerStarterTwo oneP = new PokerStarterTwo(onePairCards);
        System.out.println("One Pair test: " + oneP.onePair());

        // Test High Card
        Card[] highCardCards = new Card[5];
        highCardCards[0] = new Card("Hearts", "2");
        highCardCards[1] = new Card("Spades", "5");
        highCardCards[2] = new Card("Clubs", "8");
        highCardCards[3] = new Card("Diamonds", "J");
        highCardCards[4] = new Card("Hearts", "A");
        PokerStarterTwo highC = new PokerStarterTwo(highCardCards);
        System.out.println("High Card test: " + highC.highCard());

        // Test Edge Case Not a royal flush
        Card[] notRoyalCards = new Card[5];
        notRoyalCards[0] = new Card("Hearts", "10");
        notRoyalCards[1] = new Card("Spades", "J");
        notRoyalCards[2] = new Card("Hearts", "Q");
        notRoyalCards[3] = new Card("Hearts", "K");
        notRoyalCards[4] = new Card("Hearts", "A");
        PokerStarterTwo notRoyal = new PokerStarterTwo(notRoyalCards);
        System.out.println("Not Royal Flush (mixed suits) test: " + notRoyal.royalFlush());

        // Test Edge Case Not a straight
        Card[] notStraightCards = new Card[5];
        notStraightCards[0] = new Card("Hearts", "3");
        notStraightCards[1] = new Card("Spades", "4");
        notStraightCards[2] = new Card("Clubs", "5");
        notStraightCards[3] = new Card("Diamonds", "7");
        notStraightCards[4] = new Card("Hearts", "8");
        PokerStarterTwo notStr = new PokerStarterTwo(notStraightCards);
        System.out.println("Not a Straight (has gap) test: " + notStr.straight());

        // Test Edge Case Not four of a kind
        Card[] notFourKindCards = new Card[5];
        notFourKindCards[0] = new Card("Hearts", "6");
        notFourKindCards[1] = new Card("Spades", "6");
        notFourKindCards[2] = new Card("Clubs", "6");
        notFourKindCards[3] = new Card("Diamonds", "8");
        notFourKindCards[4] = new Card("Hearts", "2");
        PokerStarterTwo notFourK = new PokerStarterTwo(notFourKindCards);
        System.out.println("Not Four of a Kind (only three) test: " + notFourK.fourKind());
    }
}