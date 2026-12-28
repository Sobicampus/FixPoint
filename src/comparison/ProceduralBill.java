package comparison;

/** Procedural style: data is passed to functions. */
public class ProceduralBill {
    static final int INSPECTION_FEE = 700;

    static int calculateTotal(int[] charges) {
        int total = INSPECTION_FEE;
        for (int charge : charges) {
            total += charge;
        }
        return total;
    }

    static int calculateDiscount(int total) {
        return total > 25000 ? total / 10 : 0;
    }

    public static void main(String[] args) {
        int[] charges = {15000, 6500, 9000};
        int total = calculateTotal(charges);
        int discount = calculateDiscount(total);

        System.out.println("Total:    LKR " + total);
        System.out.println("Discount: LKR " + discount);
        System.out.println("To pay:   LKR " + (total - discount));
    }
}