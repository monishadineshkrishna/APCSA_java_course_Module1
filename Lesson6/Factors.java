import java.util.Scanner;

public class Factors {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int number = scr.nextInt();
        int factorial = 1;

        for(int i=1;i<=number;i++){
            factorial = factorial * i;
        }

        System.out.println("Factorial of "+number+" is "+factorial);
        scr.close();

    }
}
