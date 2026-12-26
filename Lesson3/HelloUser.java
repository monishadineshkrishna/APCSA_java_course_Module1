import java.util.Scanner;

public class HelloUser{
    public static void main(String[] args) {
     
        Scanner scr = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = scr.nextLine();
        System.out.println("The string is "+str);

        System.out.println("Enter a number: ");
        int number = scr.nextInt();
        System.out.println("The number is: "+number);

        System.out.println("Enter a float number:");
        float num = scr.nextFloat();
        System.out.println("The float number is: "+num);

        scr.close();
    }
}