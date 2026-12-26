import java.util.Scanner;

public class Ratingsystem {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);

        System.out.println("Enter your rating for the movie between 1,00,000: ");

        int rating = scr.nextInt();

        if (rating == 5000) {
            System.out.println("Good movie");
        } else if (rating > 25000 && rating == 25000) {
            System.out.println("Better movie");
        } else if (rating > 45000 && rating < 70000) {
            System.out.println("Best movie");
        } else if (rating > 75000) {
            System.out.println("Out of the world movie");
        } else {
            System.out.println("Rate properly");
        }

    }
}
