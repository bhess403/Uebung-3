package h2;

public class H2_main {

    public static void main(String[] args) {

        int jahr = 2024;
        boolean schalt = false;

        if(jahr % 4 == 0 && jahr % 100 == 0 && jahr % 400 == 0) {
            System.out.println(jahr +" ist ein Schaltjahr");
        } else if (jahr % 100 == 0 && jahr % 4 == 0) {
            System.out.println(jahr +" ist kein Schaltjahr");
        } else if (jahr % 4 == 0) {
            System.out.println(jahr +" ist ein Schaltjahr");
        } else {
            System.out.println(jahr +" ist kein Schaltjahr");
        }
    }
}
