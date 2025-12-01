package p2;


public class P2_Main {
    public static void main(String[] args) {
        int [] numberstest = {1,2,3,4,1};

        boolean ergebnis = pairwiseDifferent(numberstest);
        System.out.println("Ist das Array paarweise verschieden? " +ergebnis);

    }
    public static boolean pairwiseDifferent(int[] someNumbers) {
        for ( int i = 0; i < someNumbers.length; i++) {
            for (int j = i + 1; j < someNumbers.length; j++) {
                if (someNumbers[i] == someNumbers[j]) {
                    return false;
                }
            }
        }
        return true;
    }

}
