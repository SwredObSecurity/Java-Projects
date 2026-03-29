package BookHospitalAppointment.JOptionPane;
import javax.swing.JOptionPane;
import java.io.FileNotFoundException;

public class JOPBookHospitalAppointment {
    public static void main(String[] args) {
        String name = JOptionPane.showInputDialog("Who is the appointment for?");
        if (name == null) {
            System.exit(0);
        }
        while (name.isEmpty()) {
            name = JOptionPane.showInputDialog("Who is the appointment for?\nCannot be empty");
            if (name == null) {
                System.exit(0);
            }
        }

        String DOB = JOptionPane.showInputDialog("What is the Date Of Birth of "+name+"?");
        if (DOB == null) {
            System.exit(0);
        }
        while (DOB.isEmpty()) {
            DOB = JOptionPane.showInputDialog("What is the Date Of Birth of "+name+"?\nCannot be empty");
            if (DOB == null) {
                System.exit(0);
            }
        }

        String address = JOptionPane.showInputDialog("What is "+name+"'s address?");
        if (address == null) {
            System.exit(0);
        }
        while (address.isEmpty()) {
            address = JOptionPane.showInputDialog("What is "+name+"'s address?\nCannot be empty");
            if (address == null) {
                System.exit(0);
            }
        }

        String time = JOptionPane.showInputDialog("When does "+name+" want the appointment?");
        if (time == null) {
            System.exit(0);
        }
        while (time.isEmpty()) {
            time = JOptionPane.showInputDialog("When does \"+name+\" want the appointment?\nCannot be empty");
            if (time == null) {
                System.exit(0);
            }
        }

        String place = JOptionPane.showInputDialog("Where does "+name+" want the appointment?");
        if (place == null) {
            System.exit(0);
        }
        while (place.isEmpty()) {
            place = JOptionPane.showInputDialog("Where does "+name+"want the appointment\nCannot be empty");
            if (place == null) {
                System.exit(0);
            }
        }

        String reason = JOptionPane.showInputDialog("Why does "+name+" need the appointment?");
        if (reason == null) {
            System.exit(0);
        }
        while (reason.isEmpty()) {
            reason = JOptionPane.showInputDialog("Why does "+name+" need the appointment\nCannot be empty");
            if (reason == null) {
                System.exit(0);
            }
        }

        try {
            var diskWriter = new java.io.PrintStream("D:\\Java Coding Nafi\\Programs Written By Nafi - Programing Language JAVA\\src\\DataFiles\\"+name+"AppointmentInfo.txt");
            diskWriter.println(name+"\n"+address+"\n"+DOB+"\n"+place+"\n"+time+"\n"+reason);
            diskWriter.close();
            JOptionPane.showMessageDialog(null,"Appointment Booked!");
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null,e.getStackTrace());
        }
    }
}