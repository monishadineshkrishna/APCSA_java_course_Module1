 import java.util.Scanner;

public class RotateNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int lastDigit = num % 10;
        int remaining = num / 10;

        int digits = 0;
        int temp = remaining;

        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }

        int rotated = lastDigit * (int)Math.pow(10, digits) + remaining;

        System.out.println("Rotated number: " + rotated);

        sc.close();
    }
} 
    

