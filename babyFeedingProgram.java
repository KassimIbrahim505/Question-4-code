public class babyFeedingProgram {
    public static void main(String[] args){
        double porridgeLitres = 2.0;
        double milkLitres = 2.0;
        double cupSize = 0.5;

        // Calculate number of feeds
        int porridgeFeeds = (int)(porridgeLitres / (cupSize / 2.0)); //half cup each time
        int milkFeeds = (int)(milkLitres / cupSize); // full cup  each time

        int timePorridge = porridgeFeeds * 45; // minutes
        int timeMilk = milkFeeds * 30; // minutes
        int totalTime = timePorridge + timeMilk;

        System.out.println("Total time to finish porridge: "+ timePorridge + "minutes");
        System.out.println("Total time to finish milk: "+ timeMilk + "minutes");
        System.out.println("Total time to finish all feeds: "+ totalTime + "minutes");

    }
}
