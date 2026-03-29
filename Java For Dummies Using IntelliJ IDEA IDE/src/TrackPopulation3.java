public class TrackPopulation3 {
    public static void main(String [] args) {
        var smackOverARPop = new City();
        smackOverARPop.population = 2232;
        birth(smackOverARPop);
        System.out.println(smackOverARPop.population);
    }

    static void birth(City aC) {
        aC.population++;
    }
}