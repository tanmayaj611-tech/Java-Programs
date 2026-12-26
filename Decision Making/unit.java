
import java.util.*;

public class unit {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the unit");
        int unit = sc.nextInt();

        if (unit <= 50) {
            double Bill = unit * 0.50;
            System.out.println("Electricity bill = " + Bill);
        }
        else if (unit <= 100) {
            double Bill = 25 + (unit - 50) * 0.75;
            System.out.println("Electricity bill = " + Bill);
        }
        else if (unit <= 150) {
            double Bill = 62.5 + (unit - 100) * 1.20;
            System.out.println("Electricity bill = " + Bill);
        }
        else if (unit <= 250) {
            double Bill = 122.5 + (unit - 150) * 1.50;
            System.out.println("Electricity bill = " + Bill);
        }
        else {
            double Bill = 197.5 + (unit - 250) * 1.50;
			double totalBill = Bill + (Bill * 20 / 100);

			System.out.println("Electricity bill = " + totalBill);
        }
    }
}
