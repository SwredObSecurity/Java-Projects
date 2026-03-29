//Java For Dummies Listing 4-6: Using Reference Types
public class ShowAFrame {
    public static void main(String[] args) {
        var myFrame = new javax.swing.JFrame();
        String myTitle = "Blank Frame";
        myFrame.setTitle(myTitle);
        myFrame.setSize(300, 300);
        myFrame.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
        myFrame.setVisible(true);
    }
}