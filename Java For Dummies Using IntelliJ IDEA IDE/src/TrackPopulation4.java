//Java For Dummies Listing 10-14: Here, Have a City
public class TrackPopulation4 {
    public static void main(String [] args) {
        var smackOverARPop = new City();
        smackOverARPop.population = 2232;
        smackOverARPop = doBirth(smackOverARPop);
        System.out.println(smackOverARPop.population);
    }
    static City doBirth(City c) {
        var a = new City();
        a.population = c.population + 1;
        return a;
    }
}