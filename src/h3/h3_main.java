package h3;

public class h3_main {
    public static void main(String[] args) {
            int[] a1 = { 1, 2, 3, 2 };
            int[] b1 = { 2, 3, 1, 2 };
            System.out.println("Test 1 (Erwartet: true) -> " + compareArraysVal(a1, b1));

            int[] a2 = { 1, 2, 2 };
            int[] b2 = { 1, 1, 2 };
            System.out.println("Test 2 (Erwartet: false) -> " + compareArraysVal(a2, b2));

            int[] a3 = { 1, 2, 3 };
            int[] b3 = { 1, 2, 4 };
            System.out.println("Test 3 (Erwartet: false) -> " + compareArraysVal(a3, b3));
        }


    public static boolean compareArraysVal(int[] a, int[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (count(a,a[i])!=count(b, a[i])){
                return false;
        }
        }
        return true;


    }
    public static int count(int[] array, int numberToSearch) {
        int anzahl = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] == numberToSearch) {
                anzahl++;
            }
        }
        return anzahl;
    }
    }



