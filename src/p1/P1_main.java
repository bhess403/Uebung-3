package p1;

public class P1_main {

    public static void main(String[] args) {

        int wuerfel = (int)(Math.random() * 6) + 1;

        if (wuerfel == 1 || wuerfel == 4) {
            System.out.println( wuerfel + " : Sie haben gewonnen :D");
        } else if (wuerfel == 5) {
            System.out.println( wuerfel + " : Es gilt unentschieden :|");
        } else {
            System.out.println(wuerfel + " : Sie haben verloren :(");
        }


    }


}
