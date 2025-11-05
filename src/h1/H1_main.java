package h1;

public class H1_main {

    public static void main(String[] args) {

        double guthaben = -100;
        double monEingang = 200;
        int rating = -2;
        boolean warnhinweis = false;
        boolean negativ = false;

        if (guthaben < 0) {
            negativ = true;
        } else if (guthaben == 0) {
            rating = rating + 2;
        } else if (guthaben > 0) {
            rating = rating +3;
        }

        if (guthaben < 0 && monEingang >= Math.abs(guthaben)) {
            rating = rating + 1;
        } else if (guthaben < 0 && monEingang < Math.abs(guthaben)) {
            rating = rating - 1;
        }

        if (guthaben < 0 && monEingang < Math.abs(guthaben) && rating < 0) {
            warnhinweis = true;
        } else {
            warnhinweis = false;
        }

        System.out.println("Negativer Kontostand: " + negativ);
        System.out.println("Rating: " + rating);
        System.out.println("Warnhinweis: " + warnhinweis);
    }
}
