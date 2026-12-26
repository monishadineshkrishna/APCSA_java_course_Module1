import java.util.Scanner;

public class SumtillN {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);

        System.out.println("Enter a number (n): ");
        int n = scr.nextInt();
        int sum =0;
        for (int i=0;i<=n;i++){
            sum += i;
        }
        System.out.println("The sum of "+ n +" is " +sum);

        scr.close();
    }
}
