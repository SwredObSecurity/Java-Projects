//Java For Dummies Listing 10-11: This Program works
public class TrackPopulation2 {
    public static void main(String [] args) {
        int smackOverARPop = 2232;

        smackOverARPop = birth(smackOverARPop);
        System.out.println(smackOverARPop);
    }
    static int birth(int x) {
        return x++;
    }
}