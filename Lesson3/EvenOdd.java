import java.util.Scanner;
public class EvenOdd {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int number = scr.nextInt();
        if (number % 2 == 0){
            System.out.println("The given number is even");
        }
        else{
            System.out.println("The given number is odd");
        }
        scr.close();
    }
}
