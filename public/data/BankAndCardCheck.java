/**
 * BankAndCardCheck.java — acceptance test for Lesson 5.4 (Card.java & BankAccount.java).
 *
 * HOW TO RUN
 *   javac Card.java BankAccount.java BankAndCardCheck.java
 *   java BankAndCardCheck        (runs all 4 parts)
 *   java BankAndCardCheck 1      (runs only Part 1; 2 through 4 run one part each)
 */
public class BankAndCardCheck {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        int part = 0;
        if (args.length > 0) {
            try {
                part = Integer.parseInt(args[0]);
            } catch (NumberFormatException ignored) {
                part = 0;
            }
        }
        if (part < 1 || part > 4) {
            part = 0;
        }

        System.out.println("Card & BankAccount acceptance test (Lesson 5.4)");
        if (part > 0) {
            System.out.println("Running Part " + part + " only (run without args to test all parts)");
        }
        System.out.println("===============================================");

        if (part == 0 || part == 1) testCardClass();
        if (part == 0 || part == 2) testBankStaticAndConstructor();
        if (part == 0 || part == 3) testDepositWithdrawInterest();
        if (part == 0 || part == 4) testTransferAndToString();

        System.out.println();
        System.out.println("===============================================");
        System.out.println(passed + " passed, " + failed + " failed");
        if (failed == 0) {
            if (part == 0) {
                System.out.println("All checks passed! Your Card & BankAccount meet the AP spec.");
            } else {
                System.out.println("Part " + part + " passed! Run without arguments to test every part.");
            }
        } else {
            System.out.println("Fix the FAIL lines above, recompile, and run again.");
        }
    }

    private static boolean approx(double a, double b) {
        return Math.abs(a - b) < 1e-6;
    }

    private static void testCardClass() {
        section("Part 1: Card constructors, getters, toString & beats(Card other)");

        Card def = new Card();
        check("Card() defaults to \"Spades\", \"Ace\", pointValue=11",
                "Spades".equals(def.getSuit()) && "Ace".equals(def.getRank())
                        && def.getPointValue() == 11);

        Card twoArg = new Card("Hearts", "7");
        check("Card(suit, rank) sets pointValue=0 (Deck compatibility)",
                "Hearts".equals(twoArg.getSuit()) && "7".equals(twoArg.getRank())
                        && twoArg.getPointValue() == 0);

        Card threeArg = new Card("Diamonds", "Queen", 12);
        check("Card(suit, rank, pointValue) stores all fields and formats toString()",
                "Diamonds".equals(threeArg.getSuit()) && "Queen".equals(threeArg.getRank())
                        && threeArg.getPointValue() == 12
                        && "Queen of Diamonds".equals(threeArg.toString()));

        Card tie = new Card("Clubs", "Queen", 12);
        check("beats(other): Queen(12) beats Ace(11), does NOT beat tie(12), handles null safely",
                threeArg.beats(def) && !def.beats(threeArg)
                        && !threeArg.beats(tie) && !threeArg.beats(null));

        check("Card fields are all private", Card.class.getFields().length == 0);
    }

    private static void testBankStaticAndConstructor() {
        section("Part 2: BankAccount static counters & constructor validation");

        int startTotal = BankAccount.getTotalAccounts();
        int startNext = BankAccount.getNextAccountNumber();

        BankAccount a1 = new BankAccount("Alice", 500.0);
        BankAccount a2 = new BankAccount("Bob", 100.0);

        check("static nextAccountNumber starts at 1001 and increments per account",
                startNext >= 1001 && a1.getAccountNumber() == startNext
                        && a2.getAccountNumber() == startNext + 1
                        && BankAccount.getNextAccountNumber() == startNext + 2);

        check("static totalAccounts increments cleanly across instances",
                BankAccount.getTotalAccounts() == startTotal + 2
                        && "Alice".equals(a1.getOwnerName()) && approx(a1.getBalance(), 500.0)
                        && "Bob".equals(a2.getOwnerName()) && approx(a2.getBalance(), 100.0));

        BankAccount invalid = new BankAccount("", -250.0);
        check("blank/null owner defaults to \"Unknown\" and negative deposit clamps to 0.0",
                "Unknown".equals(invalid.getOwnerName()) && approx(invalid.getBalance(), 0.0));

        check("BankAccount fields (instance and static) are all private",
                BankAccount.class.getFields().length == 0);
    }

    private static void testDepositWithdrawInterest() {
        section("Part 3: Validated deposit, withdraw & applyInterest");

        BankAccount acc = new BankAccount("Alice", 500.0);
        check("deposit(200.0) returns true and updates balance to 700.0",
                acc.deposit(200.0) && approx(acc.getBalance(), 700.0));

        check("NEGATIVE DEPOSIT GUARD: deposit(-50.0) and deposit(0.0) return false (balance stays 700.0)",
                !acc.deposit(-50.0) && !acc.deposit(0.0) && approx(acc.getBalance(), 700.0));

        check("withdraw(100.0) returns true and drops balance to 600.0",
                acc.withdraw(100.0) && approx(acc.getBalance(), 600.0));

        check("OVERDRAFT & NEGATIVE WITHDRAW GUARD: withdraw(900.0), withdraw(-10), withdraw(0) return false",
                !acc.withdraw(900.0) && !acc.withdraw(-10.0) && !acc.withdraw(0.0)
                        && approx(acc.getBalance(), 600.0));

        acc.applyInterest(5.0);
        acc.applyInterest(-3.0);
        check("applyInterest(5.0) adds 5% (600 -> 630.0); negative rates are ignored",
                approx(acc.getBalance(), 630.0));
    }

    private static void testTransferAndToString() {
        section("Part 4: Object-parameter transferTo(other, amount) & toString()");

        BankAccount src = new BankAccount("Alice", 500.0);
        BankAccount dst = new BankAccount("Bob", 100.0);

        check("valid transferTo(dst, 150.0) returns true, Alice=350.0, Bob=250.0",
                src.transferTo(dst, 150.0)
                        && approx(src.getBalance(), 350.0)
                        && approx(dst.getBalance(), 250.0));

        check("OVERDRAFT TRANSFER GUARD: transferTo(dst, 999.0) returns false; NEITHER account changes!",
                !src.transferTo(dst, 999.0)
                        && approx(src.getBalance(), 350.0)
                        && approx(dst.getBalance(), 250.0));

        check("NULL, SELF & NEGATIVE GUARD: rejects null, self-transfer, and non-positive amounts",
                !src.transferTo(null, 50.0) && !src.transferTo(src, 50.0)
                        && !src.transferTo(dst, -25.0) && !src.transferTo(dst, 0.0)
                        && approx(src.getBalance(), 350.0) && approx(dst.getBalance(), 250.0));

        String expected = "Account #" + src.getAccountNumber() + " (Alice): $350.00";
        check("toString() exact currency format: \"" + expected + "\"",
                expected.equals(src.toString()));
    }

    private static void section(String name) {
        System.out.println();
        System.out.println(name);
    }

    private static void check(String label, boolean ok) {
        if (ok) {
            passed++;
            System.out.println("  PASS  " + label);
        } else {
            failed++;
            System.out.println("  FAIL  " + label);
        }
    }
}
