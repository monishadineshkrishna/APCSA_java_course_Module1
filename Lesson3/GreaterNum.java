import java.util.Scanner;
public class GreaterNum {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        System.out.println("Enter the number to compare: ");
        int number = scr.nextInt();

        if(number > 10){
            System.out.println("The number is greater than 10");
        }
        else{
            System.out.println("The number is less than 10");
        }
    scr.close();
    }
}
