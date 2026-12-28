package comparison;

import java.util.ArrayList;
import java.util.List;

/** Object-oriented style: the object keeps its data and behaviour together. */
public class ObjectBill {
    private static final int INSPECTION_FEE = 700;
    private final List<Integer> charges = new ArrayList<>();

    public void addCharge(int charge) {
        charges.add(charge);
    }

    public int getTotal() {
        int total = INSPECTION_FEE;
        for (int charge : charges) {
            total += charge;
        }
        return total;
    }

    public int getDiscount() {
        int total = getTotal();
        return total > 25000 ? total / 10 : 0;
    }

    public static void main(String[] args) {
        ObjectBill bill = new ObjectBill();
        bill.addCharge(15000);
        bill.addCharge(6500);
        bill.addCharge(9000);

        System.out.println("Total:    LKR " + bill.getTotal());
        System.out.println("Discount: LKR " + bill.getDiscount());
        System.out.println("To pay:   LKR " + (bill.getTotal() - bill.getDiscount()));
    }
}