//Java For Dummies Listing 10-10: This program doesn't work
public class TrackPopulation {
    public static void main(String []args) {
        int smackOverARpop = 2232;

        birth(smackOverARpop);
        System.out.println(smackOverARpop);
    }

    static void birth(int x) {
        x++;
    }
}