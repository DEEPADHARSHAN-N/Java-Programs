
public class Billing {

    static long toPaise(String rupees) {
        String[] parts = rupees.split("\\.");
        long rupee = Long.parseLong(parts[0]);
        long paise = parts.length > 1
                ? Long.parseLong((parts[1] + "00").substring(0, 2))
                : 0;
        return rupee * 100 + paise;
    }

    static long applyDiscount(long paise, int percent) {
        long discount = (paise * percent + 50) / 100;
        return paise - discount;
    }

    static long addGst(long paise, int rate) {
        long gst = (paise * rate + 50) / 100;
        return paise + gst;
    }

    static String format(long paise) {
        return "Rs. " + paise / 100 + "."
                + String.format("%02d", paise % 100);
    }

    public static void main(String[] args) {

        System.out.println(format(toPaise("0.10")
                + toPaise("0.20")));

        long total = toPaise("199.99")
                + toPaise("49.50")
                + toPaise("10.25");

        total = applyDiscount(total, 12);
        total = addGst(total, 18);

        System.out.println("Final Bill: " + format(total));
    }
}