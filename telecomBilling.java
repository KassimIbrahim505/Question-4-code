public class telecomBilling {
    public static void main(String[] args){
        double airtimeLoaded = 10000;
        double tax = 0.10 * airtimeLoaded;
        double balanceAfterTax = airtimeLoaded - tax;

        int callDurationSeconds = 5 * 60; //5minutes = 300seconds
        double callCost = callDurationSeconds * 200;

        double finalBalance = balanceAfterTax - callCost;

        System.out.println("Initial Airtime: UGX "+airtimeLoaded);
        System.out.println("Service Charge (10%): UGX "+tax);
        System.out.println("Balance after service charge: UGX "+ balanceAfterTax);
        System.out.println("Final Balance: UGX "+ finalBalance);
    }
}
