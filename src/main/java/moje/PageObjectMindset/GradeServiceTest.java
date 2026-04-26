package moje.PageObjectMindset;

public class GradeServiceTest {
    public static void main(String[] args) {

        GradeService service = new GradeService();

        int[] grades = {95, 82, 67, 45, 30, 88, 100, 50, 80, 45, 20, 18, 17, 55, 89, 45, 74, 69, 92, 45};

        int A = 0;
        int B = 0;
        int C = 0;
        int D = 0;
        int F = 0;

        for (int grade : grades) {

            String result = service.getGrade(grade);
            System.out.println(grade + " → " + result);

            if (result.equals("A")) {
                A++;
            } else if (result.equals("B")) {
                B++;
            } else if (result.equals("C")) {
                C++;
            } else if (result.equals("D")) {
                D++;
            } else {
                F++;
            }
        }

        System.out.println("\n=== SUMMARY ===");
        System.out.println("A: " + A);
        System.out.println("B: " + B);
        System.out.println("C: " + C);
        System.out.println("D: " + D);
        System.out.println("F: " + F);
    }
}