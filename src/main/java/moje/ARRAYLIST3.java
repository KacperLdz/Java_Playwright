package moje;

import java.util.ArrayList;

import static java.util.Collections.max;

public class ARRAYLIST3 {
    public static void main(String[] args) {
        ArrayList<Integer> liczby = new ArrayList<>();
        liczby.add(5);
        liczby.add(10);
        liczby.add(3);
        liczby.add(8);
        //wypisuje elementy listy
        for (int i =0;i < liczby.size();i++){
            System.out.println(liczby.get(i));
        }
        //Max
        System.out.println("Max: " + max(liczby));
    }
}
