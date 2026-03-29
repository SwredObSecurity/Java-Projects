package BookHospitalAppointment;

public class  BookHospitalAppointment {
    public static void main(String[] args) throws java.io.FileNotFoundException{
        try (var keyboard = new java.util.Scanner(System.in)) {
                System.out.print("Who is the appointment for? ");
                String name = keyboard.nextLine();

                System.out.print("What is the Date Of Birth of " + name + "? ");
                String DOB = keyboard.nextLine();

                System.out.print("What is " + name + "'s address? ");
                String address = keyboard.nextLine();

                System.out.print("What is the appointment for? (MUST PUT IN ONE LINE) ");
                String reason = keyboard.nextLine();

                System.out.print("When do you want the appointment? ");
                String time = keyboard.nextLine();

                System.out.print("Where do you want the appointment at? ");
                String place = keyboard.nextLine();
                keyboard.close();

                var diskWriter = new java.io.PrintStream("D:/Java Coding Nafi/Programs Written By Nafi - Programing Language JAVA/src/DataFiles/"+name+"AppointmentInfo.txt");

                diskWriter.println(name + "\n" + address + "\n" + DOB + "\n" + place + "\n" + time + "\n" + reason);
                diskWriter.close();

                System.out.print("Appointment Booked!");

        }
    }
}