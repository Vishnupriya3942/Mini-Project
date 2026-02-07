
package consoleproject;
public class BillCalculator {

    public Bill generateBill(double units) {
        double energyCharge;

        
        if (units <= 100) {
            energyCharge = units * 1.5;
        } else if (units <= 200) {
            energyCharge = (100 * 1.5) + ((units - 100) * 2.5);
        } else if (units <= 300) {
            energyCharge = (100 * 1.5) + (100 * 2.5) + ((units - 200) * 4);
        } else {
            energyCharge = (100 * 1.5) + (100 * 2.5) + (100 * 4) + ((units - 300) * 5);
        }

        
        double fixedCharge = 50.0;

                double gst = 0.18 * (energyCharge + fixedCharge);

                double total = energyCharge + fixedCharge + gst;

       

        return new Bill(units, energyCharge, fixedCharge, gst, total);
    }
}