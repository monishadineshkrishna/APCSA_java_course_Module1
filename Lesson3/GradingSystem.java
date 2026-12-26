import java.util.Scanner;
public class GradingSystem {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        System.out.println("Enter your mark: ");

        int mark = scr.nextInt();

        if (mark > 90){
            System.out.println("O");
        }
        else if (mark >80 && mark <= 90){
            System.out.println("A+");
        } else if (mark > 70 && mark <= 80) {
            System.out.println("A");
        } else if (mark > 60 && mark <= 70) {
            System.out.println("B");
        } else {
            System.out.println("C");
        }
    scr.close();    

    }
}
