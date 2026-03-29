package ATM;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.concurrent.ThreadLocalRandom;

public class ATM {

    static Scanner keyboard = new Scanner(System.in);
    static final String PATH = "D:\\Java Coding Nafi\\Programs Written By Nafi - Programing Language JAVA\\src\\DataFiles\\";

    public static void main(String[] args) throws FileNotFoundException {
        while (true) {
            welcome();
        }
    }

    public static void welcome() throws FileNotFoundException {

        System.out.println("""
                Welcome to the ATM!

                0 - Become a member
                1 - Check Balance
                2 - Deposit Money
                3 - Withdraw Money
                4 - Transfer Money
                5 - Check Card Number
                6 - Change PIN
                7 - Cancel Membership
                8 - Exit

                Choose an option:
                """);

        int choice = keyboard.nextInt();
        keyboard.nextLine();

        switch (choice) {

            case 0 -> member();
            case 1 -> balance();
            case 2 -> deposit();
            case 3 -> withdraw();
            case 4 -> transfer();
            case 5 -> number();
            case 6 -> changePin();
            case 7 -> cancelMembership();
            case 8 -> System.exit(0);
            default -> System.out.println("Invalid choice");
        }
    }

    public static void member() throws FileNotFoundException {

        System.out.println("Enter Name:");
        String name = keyboard.nextLine();

        long cardNo = ThreadLocalRandom.current().nextLong(100000000000L,999999999999L);
        int pin = ThreadLocalRandom.current().nextInt(1000,9999);

        Card card = new Card(name,0.0,cardNo,pin);

        System.out.println("Your Card Number: " + card.getCardNo());
        System.out.println("Your PIN: " + card.getPin());
        System.out.println("Balance: £0.0");
    }

    public static Card loadMember(String name) throws FileNotFoundException {

        Scanner diskScanner = new Scanner(new File(PATH + name + ".txt"));

        Card member = new Card(
                diskScanner.nextLine(),
                diskScanner.nextDouble(),
                diskScanner.nextLong(),
                diskScanner.nextInt()
        );

        diskScanner.close();
        return member;
    }

    public static void balance() throws FileNotFoundException {

        System.out.println("Enter your name:");
        String name = keyboard.nextLine();

        Card member = loadMember(name);

        System.out.println("Enter Card Number:");
        long cardNo = keyboard.nextLong();

        System.out.println("Enter PIN:");
        int pin = keyboard.nextInt();
        keyboard.nextLine();

        if(member.same(cardNo,pin)){
            System.out.println("Current Balance: £" + member.getBalance());
        } else {
            System.out.print("Details do not match.\n0 - Retry\n1 - Menu\n2 - Exit\n");
            switch (keyboard.nextInt()) {
                case 0 -> balance();
                case 1 -> welcome();            }
        }
    }

    public static void deposit() throws FileNotFoundException {

        System.out.println("Enter your name:");
        String name = keyboard.nextLine();

        Card member = loadMember(name);

        System.out.println("Enter Card Number:");
        long cardNo = keyboard.nextLong();

        System.out.println("Enter PIN:");
        int pin = keyboard.nextInt();

        if(member.same(cardNo,pin)){

            System.out.println("Amount to deposit:");
            double amount = keyboard.nextDouble();

            member.setBalance(member.getBalance() + amount);

            System.out.println("Deposit successful.");
            System.out.println("New Balance: £" + member.getBalance());

        } else {
            System.out.println("Details do not match.");
        }

        keyboard.nextLine();
    }

    public static void withdraw() throws FileNotFoundException {

        System.out.println("Enter your name:");
        String name = keyboard.nextLine();

        Card member = loadMember(name);

        System.out.println("Enter Card Number:");
        long cardNo = keyboard.nextLong();

        System.out.println("Enter PIN:");
        int pin = keyboard.nextInt();

        if(member.same(cardNo,pin)){

            System.out.println("Amount to withdraw:");
            double amount = keyboard.nextDouble();

            if(amount > member.getBalance()){
                System.out.println("Insufficient balance.");
                return;
            }

            member.setBalance(member.getBalance() - amount);

            System.out.println("Withdrawal successful.");
            System.out.println("New Balance: £" + member.getBalance());

        } else {
            System.out.println("Details do not match.");
        }

        keyboard.nextLine();
    }

    public static void transfer() throws FileNotFoundException {

        System.out.println("Enter your name:");
        String name = keyboard.nextLine();

        Card sender = loadMember(name);

        System.out.println("Enter Card Number:");
        long cardNo = keyboard.nextLong();

        System.out.println("Enter PIN:");
        int pin = keyboard.nextInt();
        keyboard.nextLine();

        if(sender.same(cardNo,pin)){

            System.out.println("Amount to transfer:");
            double amount = keyboard.nextDouble();
            keyboard.nextLine();

            if(amount > sender.getBalance()){
                System.out.println("Insufficient balance.");
                return;
            }

            System.out.println("Enter receiver name:");
            String receiverName = keyboard.nextLine();

            Card receiver = loadMember(receiverName);

            sender.setBalance(sender.getBalance() - amount);
            receiver.setBalance(receiver.getBalance() + amount);

            System.out.println("Transfer successful.");

        } else {
            System.out.println("Details do not match.");
        }
    }

    public static void number() throws FileNotFoundException {

        System.out.println("Enter your name:");
        String name = keyboard.nextLine();

        Scanner diskScanner = new Scanner(new File(PATH + name + ".txt"));

        diskScanner.nextLine();
        diskScanner.nextLine();

        System.out.println("Card Number: " + diskScanner.nextLine());

        diskScanner.close();
    }

    public static void changePin() throws FileNotFoundException {

        System.out.println("Enter your name:");
        String name = keyboard.nextLine();

        Card member = loadMember(name);

        System.out.println("Enter Card Number:");
        long cardNo = keyboard.nextLong();

        System.out.println("Enter current PIN:");
        int pin = keyboard.nextInt();

        if(member.same(cardNo,pin)){

            System.out.println("Enter new PIN:");
            int newPin = keyboard.nextInt();

            if(newPin < 1000 || newPin > 9999){
                System.out.println("PIN must be 4 digits.");
                return;
            }

            member.setPin(newPin);

            System.out.println("PIN successfully changed.");
        }
    }

    public static void cancelMembership() throws FileNotFoundException {

        System.out.println("Enter your name:");
        String name = keyboard.nextLine();

        File file = new File(PATH + name + ".txt");

        if(!file.exists()){
            System.out.println("Member not found.");
            return;
        }

        Card member = loadMember(name);

        System.out.println("Enter Card Number:");
        long cardNo = keyboard.nextLong();

        System.out.println("Enter PIN:");
        int pin = keyboard.nextInt();

        if(member.same(cardNo,pin)){
            file.delete();
            System.out.println("Membership cancelled.");
        } else {
            System.out.println("Details do not match.");
        }
    }
}