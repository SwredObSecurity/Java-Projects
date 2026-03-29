package Mail;

import java.io.*;
import java.net.Socket;
import java.util.Base64;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

public class Mail {
	public Mail(String mailAdd,String sub,String content){
        String host = "smtp.gmail.com";
        int port = 587;
        String user = "nafimiatal@gmail.com";
        // REPLACE THIS with your 16-character App Password (no spaces needed)
        String pass = "baiz diaf kknl lpqr";

        try (Socket socket = new Socket(host, port)) {
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter writer = new PrintWriter(new OutputStreamWriter(socket.getOutputStream()), true);

            // 1. Initial Greeting
            readResponse(reader);

            // 2. Initial EHLO
            sendCommand(writer, reader, "EHLO localhost");

            // 3. STARTTLS Handshake (Required for Gmail)
            sendCommand(writer, reader, "STARTTLS");
            
            // Create an SSLContext that trusts the remote certificate (to avoid PKIX path errors)
            SSLContext sslContext = SSLContext.getInstance("TLS");
            sslContext.init(null, new TrustManager[] {
                    new X509TrustManager() {
                        @Override
                        public void checkClientTrusted(X509Certificate[] chain, String authType) { }

                        @Override
                        public void checkServerTrusted(X509Certificate[] chain, String authType) { }

                        @Override
                        public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
                    }
            }, new SecureRandom());

            SSLSocketFactory factory = sslContext.getSocketFactory();

            // Upgrade to a secure SSL/TLS socket
            try (SSLSocket secureSocket = (SSLSocket) factory.createSocket(socket, host, port, true)) {
                reader = new BufferedReader(new InputStreamReader(secureSocket.getInputStream()));
                writer = new PrintWriter(new OutputStreamWriter(secureSocket.getOutputStream()), true);

                // 4. Encrypted EHLO & Authentication
                sendCommand(writer, reader, "EHLO localhost");
                sendCommand(writer, reader, "AUTH LOGIN");

                writer.println(Base64.getEncoder().encodeToString(user.getBytes()));
                readResponse(reader);

                writer.println(Base64.getEncoder().encodeToString(pass.getBytes()));
                readResponse(reader);

                // 5. Sender and Recipient (Your specified emails)
                sendCommand(writer, reader, "MAIL FROM:<nafimiatal@gmail.com>");
                sendCommand(writer, reader, "RCPT TO:<"+mailAdd+">");

                // 6. Data Transfer
                sendCommand(writer, reader, "DATA");
                writer.println("Subject: "+sub);
                writer.println("From: nafimiatal@gmail.com");
                writer.println("To: "+mailAdd);
                writer.println(""); // CRITICAL: Blank line separating headers from body
                writer.println(content);
                writer.println(".");
                readResponse(reader);

                // 7. Termination
                sendCommand(writer, reader, "QUIT");
            }
        } catch (Exception e) {
            System.err.println("Connection Error: " + e.getMessage());
        }
    }

    private static void sendCommand(PrintWriter writer, BufferedReader reader, String cmd) throws IOException {
        writer.println(cmd);
        System.out.println("C: " + cmd);
        readResponse(reader);
    }

    private static void readResponse(BufferedReader reader) throws IOException {
        String response;
        // This handles multi-line responses (lines starting with '250-')
        while ((response = reader.readLine()) != null) {
            System.out.println("S: " + response);
            // If the 4th character is a space (not a hyphen), the response is finished
            if (response.length() >= 4 && response.charAt(3) == ' ') break;
            if (response.length() < 4) break;
        }
        if (response != null && (response.startsWith("4") || response.startsWith("5"))) {
            throw new IOException("SMTP Error: " + response);
        }
    }
}
