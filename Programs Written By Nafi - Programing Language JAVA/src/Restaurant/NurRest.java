package Restaurant;

import Mail.Mail;
import ATM.Card; 
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Properties; // Required for SSL fix

public class NurRest {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner keyboard = new Scanner(System.in);
        
        // Exact original menu formatting
        System.out.print("""
                Welcome to Nur Restaurant!
                The available items for purchase are:
                Nothing       U0       Op0
                Omelette      U7       Op1
                Flat Bread    U5       Op2
                Actimel       U6       Op3
                Tea           U5       Op4
                Cornflakes    U10      Op5
                Water/Juice   U7       Op6
                Others        U5       Report to Nur for ordering
                
                All Items to be collected from the following:
                
                Kicten                 OpA
                Dining Room            OpB
                Sofa/Sofa Side table   OpC
                
                
                Please select food and place in this order:
                0 D
                Please do not do like this:
                01 Ac
                Now order:
                """);

        // Load prices and items
        File priceFile = new File("D:\\Java Coding Nafi\\Programs Written By Nafi - Programing Language JAVA\\src\\DataFiles\\prices.txt");
        HashMap<String, Integer> prices = new HashMap<>();
        ArrayList<String> items = new ArrayList<>();
        
        Scanner sc = new Scanner(priceFile);
        while (sc.hasNextLine()) {
            String itemName = sc.nextLine().trim();
            if (itemName.isEmpty()) continue;
            if (sc.hasNextLine()) {
                int itemPrice = Integer.parseInt(sc.nextLine().trim());
                prices.put(itemName, itemPrice);
                items.add(itemName);
            }
        }
        sc.close();

        // #region agent log
        agentLog("initial", "H1", "NurRest.java:58", "Loaded price file",
                "{\"itemsSize\":" + items.size() + ",\"pricesSize\":" + prices.size() + "}");
        // #endregion

        // Initial input
        int firstChoice = keyboard.nextInt();
        String collectionPoint = keyboard.next(); // Captures OpA, OpB, OpC, etc.

        // #region agent log
        agentLog("initial", "H2", "NurRest.java:62", "Captured first choice and collection point",
                "{\"firstChoice\":" + firstChoice + ",\"collectionPoint\":\"" + escapeJson(collectionPoint) + "\"}");
        // #endregion

        if (firstChoice == 0) {
            sendOrderMail("nurejannat88@yahoo.com", "Order: Calling to see you", "Nothing else");
            System.out.println("Goodbye!");
            System.exit(0);
        }

        ArrayList<Integer> orderIndices = new ArrayList<>();
        orderIndices.add(firstChoice);

        System.out.println("Anything else? Enter 'true' followed by the index, or 'false' to finish:");
        while (keyboard.nextBoolean()) {
            System.out.print("Next order index: ");
            orderIndices.add(keyboard.nextInt());
            System.out.print("Anything else? (true/false): ");
        }

        // Calculate order details
        ArrayList<String> itemsWanted = new ArrayList<>();
        int total = 0;
        for (int index : orderIndices) {
            if (index < items.size()) {
                String name = items.get(index);
                itemsWanted.add(name);
                total += prices.get(name);
            }
        }

        System.out.print("Cash or Card: ");
        String payment = keyboard.next();

        if (payment.equalsIgnoreCase("Cash")) {
            System.out.println("Leave U" + total + " in cash here. Collection: " + collectionPoint);
            sendOrderMail("nurejannat88@yahoo.com", "Order Submission", String.join(", ", itemsWanted) + "\nTotal: " + total);
        } 
        else if (payment.equalsIgnoreCase("Card")) {
            boolean paymentDone = false;
            while (!paymentDone) {
                System.out.print("Your Name: ");
                String name = keyboard.next();
                try {
                    File f = new File("D:\\Java Coding Nafi\\Programs Written By Nafi - Programing Language JAVA\\src\\DataFiles\\" + name + ".txt");
                    Scanner scan = new Scanner(f);
                    Card member = new Card(scan.next(), scan.nextDouble(), scan.nextLong(), scan.nextInt());
                    
                    System.out.print("Card Number: ");
                    long cardNumber = keyboard.nextLong();
                    System.out.print("PIN: ");
                    int pin = keyboard.nextInt();

                    if (member.same(cardNumber, pin)) {
                        member.setBalance(member.getBalance() - total);
                        System.out.println("Order successfully placed!");

                        // #region agent log
                        agentLog("initial", "H3", "NurRest.java:115", "Card payment success",
                                "{\"name\":\"" + escapeJson(name) + "\",\"total\":" + total + "}");
                        // #endregion

                        paymentDone = true;
                    } else {
                        System.out.println("Error: Details do not match");
                    }
                    scan.close();
                } catch (FileNotFoundException e) {
                    System.out.println("Member file not found.");
                }
            }
        }
    }

    // Helper method with the SSL FIX applied
    public static void sendOrderMail(String to, String subject, String body) {
        // #region agent log
        agentLog("initial", "H4", "NurRest.java:129", "sendOrderMail called",
                "{\"to\":\"" + escapeJson(to) + "\",\"subjectLength\":" + (subject == null ? 0 : subject.length())
                        + ",\"bodyLength\":" + (body == null ? 0 : body.length()) + "}");
        // #endregion

        // You should update your Mail class constructor or method to include these props:
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        
        // THE SSL FIX: Trust the gmail host explicitly
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com"); 

        // Apply these properties inside your Mail class when creating the Session
        new Mail(to, subject, body); 
    }

    // #region agent log
    private static void agentLog(String runId, String hypothesisId, String location, String message, String dataJson) {
        long timestamp = System.currentTimeMillis();
        String json = "{\"sessionId\":\"9e7223\",\"runId\":\"" + escapeJson(runId)
                + "\",\"hypothesisId\":\"" + escapeJson(hypothesisId) + "\",\"location\":\"" + escapeJson(location)
                + "\",\"message\":\"" + escapeJson(message) + "\",\"data\":" + dataJson + ",\"timestamp\":" + timestamp
                + "}";
        try (FileWriter fw = new FileWriter("debug-9e7223.log", true);
                BufferedWriter bw = new BufferedWriter(fw);
                PrintWriter out = new PrintWriter(bw)) {
            out.println(json);
        } catch (IOException e) {
            // Swallow logging errors to avoid impacting program flow
        }
    }

    private static String escapeJson(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
    // #endregion
}

