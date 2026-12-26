import java.util.Scanner;
public class MaxMin {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        char choice ;
        int number;

        do{
            System.out.println("Enter the number: ");
            number = scr.nextInt();
            if (number > max){
               max = number;
            }
            if (number < min){
                min = number;
            }
            System.out.println("Do you want to continue y/n?");
            choice = scr.next().charAt(0);

        }while(choice=='y'  || choice=='Y');
        System.out.println("Largest number: " + max);
        System.out.println("Smallest number: " + min);

        scr.close();
    }
}
