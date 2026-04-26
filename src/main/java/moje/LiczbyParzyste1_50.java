package moje;

public class LiczbyParzyste1_50 {
    public static void main(String[] args) {
        for (int i = 1; i<=50; i++){
            if (i % 2 == 0){
                System.out.println(i);
            }
        }


        int i = 1;
        while (i <= 50){
            if (i % 2 == 0){
                System.out.println(i);
            }
            i++;
        }
    }
}
