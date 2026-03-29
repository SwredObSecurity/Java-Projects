package ReserveCoach;

public class Coach {
    private java.io.File aFile;
    private String departureLocation;
    private String departureTime;
    private String arrivalLocation;
    private String arrivalTime;
    private int amountOfPeople;

    public Coach(){
        departureLocation = "";
        departureTime = "";
        arrivalLocation = "";
        arrivalTime = "";
        amountOfPeople = 0;
    }
    public void getData(java.io.File aFile) throws java.io.FileNotFoundException {
        this.aFile = aFile;
        try (java.util.Scanner diskScanner = new java.util.Scanner(this.aFile)) {
            if (diskScanner.hasNextLine()) {
                departureLocation = diskScanner.nextLine();
            }
            if (diskScanner.hasNextLine()) {
                departureTime = diskScanner.nextLine();
            }
            if (diskScanner.hasNextLine()) {
                arrivalLocation = diskScanner.nextLine();
            }
            if (diskScanner.hasNextLine()) {
                arrivalTime = diskScanner.nextLine();
            }
            if (diskScanner.hasNextInt()) {
                amountOfPeople = diskScanner.nextInt();
            }
        }
    }
    public void display(boolean JOP,int count){
        if (JOP){
            javax.swing.JOptionPane.showMessageDialog(null,"This is coach number "+count+"\nDeparture Location: "+departureLocation+"\nDeparture Time: "+departureTime+
                    "\nArrival Location: "+arrivalLocation+"\nArrival Time: "+ arrivalTime+
                    "\nMaxium amount of people: "+amountOfPeople+"\n\n");
        } else {
            System.out.print("This is coach number "+count+"\nDeparture Location: "+departureLocation+"\nDeparture Time: "+departureTime+
                    "\nArrival Location: "+arrivalLocation+"\nArrival Time: "+ arrivalTime+
                    "\nMaxium amount of people: "+amountOfPeople+"\n\n");
        }
    }
    public void deleteFile(){
        this.aFile.delete();
    }
}