package vu.telecombilling;

public class TelecomBilling {
    public static void main(String[] args) {
        // Inputs
        double airtimeLoaded = 10000; // UGX
        double airtimeChargePercent = 10; // 10%
        int callRatePerSecond = 200; // UGX per second
        int callDurationMinutes = 5; // minutes

        // Convert call duration to seconds
        int callDurationSeconds = callDurationMinutes * 60;

        // Calculate airtime charge
        double airtimeCharge = airtimeLoaded * (airtimeChargePercent / 100.0);
        double balanceAfterCharge = airtimeLoaded - airtimeCharge;

        // Calculate call cost
        double callCost = callDurationSeconds * callRatePerSecond;

        // Calculate final balance
        double finalBalance = balanceAfterCharge - callCost;

        // Display results
        System.out.println("Airtime loaded: UGX " + airtimeLoaded);
        System.out.println("Airtime charge (10%): UGX " + airtimeCharge);
        System.out.println("Call duration: " + callDurationMinutes + " minutes");
        System.out.println("Call cost: UGX " + callCost);
        System.out.println("Final balance: UGX " + finalBalance);
    }
}
