package p2;

public class P2_main {

    public static void main(String[] args) {
        int a = 50;
        int b = 50;
        int c = 100;
        int d = 4;

        d = 0;

        if (a == b) {
            d++;
        }

        if (a == b || a == c) {
            d++;
        }
        if (a + b >= c) {
            d++;
        }
        if (a + b + c >= 100) {
            d++;
        }

        if (d == 1) {
            System.out.println("Es ist eine Eigenschaft erfüllt.");
        } else {
            System.out.println("Es sind " + d + " Eigenschaften erfüllt.");

        }
    }
}