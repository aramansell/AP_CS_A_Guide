/**
 * Card.java — Playing Card Blueprint with Overloaded Constructors & Object Comparison (Lesson 5.4, Part 1).
 *
 * Also reused in Unit 6 (Deck.java). Compile and test together with BankAccount.java:
 *   javac Card.java BankAccount.java
 *   java BankAccount
 */
public class Card {

    // TODO (Part 1): Declare private instance variables for suit, rank, and pointValue.

    /**
     * Constructs the default card: {@code "Spades"}, {@code "Ace"}, pointValue {@code 11}.
     * Chain to the 3-argument constructor using {@code this(...)}.
     */
    public Card() {
    }

    /**
     * Constructs a card with the given {@code suit} and {@code rank}, and default
     * {@code pointValue} of {@code 0}. Chain using {@code this(...)}.
     *
     * @param suit card suit (e.g., "Hearts")
     * @param rank card rank (e.g., "7" or "Queen")
     */
    public Card(String suit, String rank) {
    }

    /**
     * Constructs a card with {@code suit}, {@code rank}, and {@code pointValue}.
     *
     * @param suit       card suit
     * @param rank       card rank
     * @param pointValue numeric comparison value
     */
    public Card(String suit, String rank, int pointValue) {
    }

    /**
     * Returns the card's suit.
     *
     * @return suit name
     */
    public String getSuit() {
        return "";
    }

    /**
     * Returns the card's rank.
     *
     * @return rank label
     */
    public String getRank() {
        return "";
    }

    /**
     * Returns the card's point value.
     *
     * @return point value
     */
    public int getPointValue() {
        return 0;
    }

    /**
     * Reports whether this card strictly outranks {@code other} by {@code pointValue}.
     * Returns {@code false} if {@code other} is null.
     *
     * @param other card to compare against
     * @return true if this card's pointValue is strictly greater than other's
     */
    public boolean beats(Card other) {
        return false;
    }

    /**
     * Returns {@code "<rank> of <suit>"} (for example, {@code "Ace of Spades"}).
     *
     * @return formatted card name
     */
    @Override
    public String toString() {
        return "";
    }
}
