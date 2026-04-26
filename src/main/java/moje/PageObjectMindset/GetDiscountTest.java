
package moje.PageObjectMindset;

public class GetDiscountTest {
    public static void main(String[] args) {

        DiscountService service = new DiscountService();

        int[] amounts = {50, 120, 250, 320, 600, 90};

        int gold = 0;
        int silver = 0;
        int bronze = 0;
        int none = 0;

        for (int amount : amounts) {

            String result = service.getDiscount(amount);
            System.out.println(amount + " → " + result);

            if (result.equals("Gold discount")) {
                gold++;
            } else if (result.equals("Silver discount")) {
                silver++;
            } else if (result.equals("Bronze discount")) {
                bronze++;
            } else {
                none++;
            }
        }

        System.out.println("\n=== SUMMARY ===");
        System.out.println("Gold: " + gold);
        System.out.println("Silver: " + silver);
        System.out.println("Bronze: " + bronze);
        System.out.println("None: " + none);
    }
}