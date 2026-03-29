//Java For Dummies Listing 4-5: Using the Boolean Type
public class ElevatorFitter2 {
    public static void main(String[] args) {
        java.lang.System.out.println("""
                True or False?
                You can fit all ten of the
                Brickenchicker dectuplets
                on the elevator:""");
        int weightOfAPerson = 150, elevatorWeightLimit = 1400, numberOfPeople = elevatorWeightLimit / weightOfAPerson;
        boolean allTenOkay = numberOfPeople >= 10;
        java.lang.System.out.println(allTenOkay);
    }
}