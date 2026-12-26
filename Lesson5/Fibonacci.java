import java.util.Scanner;
public class Fibonacci {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);

        System.out.println("Enter the number (n): ");
        int number = scr.nextInt();
         int num1 = 0;
         int num2 = 1;
         int result;
        for(int i=0;i<=number;i++){

            System.out.println(num1);
            result = num1 + num2;
            num1 = num2;
            num2 = result;
            
          
          
           
        }
        scr.close();
    }
}
