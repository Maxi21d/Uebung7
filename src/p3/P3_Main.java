package p3;

public class P3_Main {

    public static void main(String[] args) {
        int[] numberstest = {-10, 10,-10};
        int ergebnis1 = methode(numberstest);
        System.out.println("Erwartet: 4, ist: " + ergebnis1);

    }

    public static int methode(int[] a) {
        int maxBetrag = -1;
        for (int i = 0; i < a.length; i++) {
            if (Math.abs(a[i]) > maxBetrag) {
                maxBetrag = Math.abs(a[i]);
            }
        }
        int zweitBetrag = -1;
        for (int j = 0; j < a.length; j++) {
            if (Math.abs(a[j]) > zweitBetrag && Math.abs(a[j]) < maxBetrag) {
                zweitBetrag = Math.abs(a[j]);
            }
        }
        if (zweitBetrag == -1) {
            return -1;
        }
        boolean positiveZahl = false;
        for (int k = 0; k < a.length; k++) {
            if (a[k] == zweitBetrag) {
                positiveZahl = true;
                break;


            }
        }
        if (positiveZahl == true) {
            return zweitBetrag;

        } else {
            return -zweitBetrag;

        }


      }
    }

