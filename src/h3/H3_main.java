package h3;

import java.awt.desktop.SystemSleepEvent;

public class H3_main {

    public static void main(String[] args) {
        int max = 5;
        int fix = 2;
        int wartend = 12;
        boolean istVoll = false;

        int differenz = max - fix;

        for (int i = 0; i < differenz; i++) {
            if (wartend > 0) {
                fix++;
                wartend--;
            }
        }

        if (max == fix) {
            istVoll = true;
        } else {
            istVoll = false;
        }

        System.out.println("Es sind " + fix + " Fixplaetze vergeben.");
        System.out.println("Es warten noch: " + wartend + " Personen.");
        if (istVoll) {
            System.out.println("Alle fixplätze sind vergeben.");
        } else {
            int freiePlaetze = max - fix;
            if (freiePlaetze == 1) {
                System.out.println("Es ist noch " + freiePlaetze + " Platz frei.");
            } else {
                System.out.println("Es sind noch " + freiePlaetze + " Plaetze frei.");
            }
        }


    }
}
