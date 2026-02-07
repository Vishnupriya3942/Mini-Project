package consoleproject;
public class Bill {
    private double units;
    private double energyCharge;
    private double fixedCharge;
    private double gst;
    private double total;

    public Bill(double units, double energyCharge, double fixedCharge, double gst, double total) {
        this.units = units;
        this.energyCharge = energyCharge;
        this.fixedCharge = fixedCharge;
        this.gst = gst;
        this.total = total;
    }

    public void printBillSummary() {


        System.out.println("\n----- BILL SUMMARY -----");
        System.out.printf("Units Consumed : %.2f units%n", units);
        System.out.printf("Energy Charges : ₹%.2f%n", energyCharge);
        System.out.printf("Fixed Charges  : ₹%.2f%n", fixedCharge);
        System.out.printf("GST (18%%)      : ₹%.2f%n", gst);
        System.out.println("--------------------------");
        System.out.printf("Total Bill     : ₹%.2f%n", total);
        System.out.println("--------------------------");
    }
}