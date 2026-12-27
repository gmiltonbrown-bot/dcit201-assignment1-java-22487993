// Name: George Gbagba | Student ID: 22487993 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Brown", "0557654321", "4321");

        System.out.println("Valid deposit 1000: " + ama.deposit(1000));
        System.out.println("Invalid deposit 0: " + ama.deposit(0));
        System.out.println("Wrong-PIN withdrawal: " + ama.withdraw(200, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(300, "1234"));
        System.out.println("Successful transfer: " + ama.transfer(kojo, 200, "1234"));
        System.out.println("Withdrawal larger than balance: " + ama.withdraw(9999, "1234"));
        ama.deposit(5000);
        System.out.println("Withdrawal breaking daily limit: " + ama.withdraw(4701, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "9876"));
        System.out.println("Withdraw with new PIN: " + ama.withdraw(100, "9876"));

        try {
            new MoMoWallet("Bad Phone", "123456789", "1234");
        } catch (IllegalArgumentException error) {
            System.out.println("Invalid phone caught: " + error.getMessage());
        }

        System.out.println(ama);
        System.out.println(kojo);
    }
}
