public class DSL {
    public static void main(String[] args) {
        String command = "TRANSFER 5000 FROM A TO B IF BALANCE > 1000";

        String[] parts = command.split(" ");

        int amount = Integer.parseInt(parts[1]);
        String sender = parts[3];
        String receiver = parts[5];
        int balanceLimit = Integer.parseInt(parts[9]);

        int balance = 2000;

        if (balance > balanceLimit) {
            System.out.println("Transferred " + amount + " from " + sender + " to " + receiver);
        } else {
            System.out.println("Transaction Failed");
        }
    }
}