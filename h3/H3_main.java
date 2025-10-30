package h3;

public class H3_main {
    public static void main(String[] args) {
        int i = 199;
        int j = 50;
        int k = -10;

        boolean bedingung1 = (i > j);     // i > j
        boolean bedingung2 = (i > 200);   // i > 200
        boolean bedingung3 = (j > 100);   // j > 100

        if (bedingung1 && !bedingung2 && !bedingung3) {
            k = 1;

        } else if (bedingung1 && bedingung2 && !bedingung3) {
            k = 2;

        } else if (bedingung1 && bedingung2 && bedingung3) {
            k = 3;

        } else if (!bedingung1 && !bedingung2 && !bedingung3) {
            k = 4;

        } else {
            k = -10;
        }
        System.out.println("Der Wert von k ist: " + k);
    }
}