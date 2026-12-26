public class MindRiddler {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;
        System.out.println("==================Guess the Answers==============");

        System.out.println("Urinary operator: " + (a++));
        System.out.println("Urinary pre-increment: " + (++a));
        System.out.println("Binary operator: "+1+2);
        System.out.println(1+2 + "=3");
        System.out.println("Binary operator with bracketes: "+(1+2));

        int increment = ++a * b++;
        System.out.println(increment);

        System.out.println("Ternary operator:");
        int largest = (a>b)?a:b;
        System.out.println("Largest: "+largest);
    }
}
