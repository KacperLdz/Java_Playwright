package moje.PageObjectMindset;

public class DiscountService {

    String getDiscount(int amount) {

        if (amount >= 500) {
            return "Gold discount";
        } else if (amount >= 300) {
            return "Silver discount";
        } else if (amount >= 100) {
            return "Bronze discount";
        } else {
            return "No discount";
        }
    }
}