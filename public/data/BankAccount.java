/**
 * BankAccount.java — Static Counters, Validated Mutators & Object Transfers (Lesson 5.4, Parts 2–4).
 *
 * Run the built-in Card & BankAccount Bench BEFORE unlocking BankAndCardCheck:
 *   javac Card.java BankAccount.java
 *   java BankAccount
 */
public class BankAccount {

    // TODO (Part 2): Declare private instance fields (accountNumber, ownerName, balance)
    // and private static fields (nextAccountNumber initialized to 1001, totalAccounts initialized to 0).

    /**
     * Constructs a new {@code BankAccount}. Defaults null or empty {@code ownerName} to
     * {@code "Unknown"} and clamps negative {@code initialDeposit} to {@code 0.0}. Assigns the
     * current {@code nextAccountNumber} (starting at 1001), advances {@code nextAccountNumber}
     * by 1, and increments {@code totalAccounts}.
     *
     * @param ownerName      account holder name
     * @param initialDeposit opening deposit (clamped to 0.0 if negative)
     */
    public BankAccount(String ownerName, double initialDeposit) {
    }

    /**
     * Returns this account's unique account number.
     *
     * @return account number
     */
    public int getAccountNumber() {
        return 0;
    }

    /**
     * Returns the account owner's name.
     *
     * @return owner name
     */
    public String getOwnerName() {
        return "";
    }

    /**
     * Returns the current balance.
     *
     * @return account balance
     */
    public double getBalance() {
        return 0.0;
    }

    /**
     * Returns the total number of {@code BankAccount} objects created so far.
     *
     * @return total accounts created
     */
    public static int getTotalAccounts() {
        return 0;
    }

    /**
     * Returns the account number that will be assigned to the next new account.
     *
     * @return next account number
     */
    public static int getNextAccountNumber() {
        return 0;
    }

    /**
     * Deposits {@code amount} into this account if {@code amount > 0}.
     *
     * @param amount amount to deposit
     * @return true if deposited; false if rejected
     */
    public boolean deposit(double amount) {
        return false;
    }

    /**
     * Withdraws {@code amount} from this account if {@code amount > 0} and
     * {@code amount <= balance}.
     *
     * @param amount amount to withdraw
     * @return true if withdrawn; false if rejected (balance unchanged)
     */
    public boolean withdraw(double amount) {
        return false;
    }

    /**
     * Applies {@code ratePercent}% interest to {@code balance} when {@code ratePercent > 0}
     * (e.g., {@code 5.0} adds 5% of the current balance). Non-positive rates are ignored.
     *
     * @param ratePercent interest rate percentage
     */
    public void applyInterest(double ratePercent) {
    }

    /**
     * Transfers {@code amount} from {@code this} account to {@code other}. Rejects null
     * destinations, self-transfers ({@code other == this}), non-positive amounts, and
     * overdrafts without altering either account.
     *
     * @param other  destination account
     * @param amount amount to transfer
     * @return true if the transfer succeeded; false otherwise
     */
    public boolean transferTo(BankAccount other, double amount) {
        return false;
    }

    /**
     * Returns a formatted summary:
     * {@code "Account #<accountNumber> (<ownerName>): $<balance with 2 decimals>"}.
     *
     * @return formatted account string
     */
    @Override
    public String toString() {
        return "";
    }

    // =========================================================================
    // CARD & BANK ACCOUNT BENCH — Run `java BankAccount` to test!
    // =========================================================================
    public static void main(String[] args) {
        System.out.println("==========================================================");
        System.out.println("   CARD & BANK ACCOUNT BENCH (Lesson 5.4)                 ");
        System.out.println("==========================================================");

        System.out.println("\n[Part 1] Card Objects & Comparison:");
        Card ace = new Card();
        Card seven = new Card("Hearts", "7", 7);
        Card two = new Card("Clubs", "2");
        System.out.println("  Default card  -> " + ace + " (pts=" + ace.getPointValue() + ")");
        System.out.println("  3-arg card    -> " + seven + " (pts=" + seven.getPointValue() + ")");
        System.out.println("  2-arg card    -> " + two + " (pts=" + two.getPointValue() + ")");
        System.out.println("  ace beats 7?  -> " + ace.beats(seven));

        System.out.println("\n[Parts 2–4] BankAccount Static Counter, Guardrails & Transfer:");
        BankAccount alice = new BankAccount("Alice", 500.0);
        BankAccount bob = new BankAccount("Bob", 100.0);
        System.out.println("  " + alice);
        System.out.println("  " + bob);
        System.out.println("  Total accounts -> " + BankAccount.getTotalAccounts()
                + ", next # -> " + BankAccount.getNextAccountNumber());

        alice.deposit(200.0);
        alice.withdraw(900.0); // should fail
        alice.applyInterest(5.0);
        System.out.println("  Alice after +200, fail -900, +5% -> " + alice);

        boolean ok = alice.transferTo(bob, 150.0);
        System.out.println("  Transfer $150 Alice -> Bob: " + ok);
        System.out.println("  Alice -> " + alice);
        System.out.println("  Bob   -> " + bob);
    }
}
