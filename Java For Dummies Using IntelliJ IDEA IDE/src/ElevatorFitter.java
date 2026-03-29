//Java For Dummies Listing 4-3: Using the Int Type
public class ElevatorFitter {
    public static void main(String[] args) {
        int weightOfAPerson = 150, elevatorWeightLimit = 1400, numberOfPeople = elevatorWeightLimit / weightOfAPerson;

        java.lang.System.out.print("You can fit ");
        java.lang.System.out.print(numberOfPeople);
        java.lang.System.out.println(" people on the elevator.");
    }
}