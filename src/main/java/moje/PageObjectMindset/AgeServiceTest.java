package moje.PageObjectMindset;

public class AgeServiceTest {
    public static void main(String[] args) {

        AgeService service = new AgeService();

        int[] ages = {10, 17, 18, 21, 15};


        int passed = 0;
        int failed = 0;

        for (int i = 0; i < ages.length; i++) {

            boolean result = service.canEnter(ages[i]);

            if (result) {
                System.out.println(ages[i] + " → Access granted");
                passed++;
            } else {
                System.out.println(ages[i] + " → Access denied");
                failed++;
            }
        }

        System.out.println("TOTAL: " + ages.length);
        System.out.println("GRANTED: " + passed);
        System.out.println("DENIED: " + failed);

    }
}