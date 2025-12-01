package h1;

public class H1_main {
    public static void main(String[] args) {
        int [] numberstestA = {2, 2,1};
        int [] numberstestB = {1, 2, 3};
        boolean gleich = isMirrorArray(numberstestA, numberstestB);
        System.out.println("Sind die Arrays gespiegelt? " +gleich);


    }
    public static boolean isMirrorArray(int[] a, int[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[b.length - 1 - i]) {
                return false;
            }
        }
               return true;
            }



    }

