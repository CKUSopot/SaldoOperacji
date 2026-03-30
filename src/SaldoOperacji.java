/**
 * 10. Napisz program SaldoOperacji, który podobnie jak w poprzednim przykładzie
 * zainicjalizuje dokładnie taką samą tablicę niesymetryczną operacje oraz
 * jednowymiarową 5-cio elementową tablicę saldo, do której przepisze sumę operacji z
 * poszczególnych dni. Program powinien wypisać zawartość tablicy saldo.
 */
public class SaldoOperacji {
    public static void main(String[] args) {
        double[][] operacje = { //operacje.length --> liczbę wierszy
                {125.50, 80.40, 247.30, 75.85}, // operacje[dzien].length --> liczba operacji w wierszu dzien
                {42.50, 11.30},
                {247.18, 156.78, 12.30},
                {11.20, 87.57, 152.34, 825.35, 311.11, 44.50},
                {24.00, 18.30, 42.82}
        };
        double[]  saldo = new double[operacje.length];
        for (int dzien = 0; dzien < operacje.length; dzien++) {

            for (int operacja = 0; operacja < operacje[dzien].length; operacja++) {
                saldo [dzien]  += operacje[dzien][operacja];
            }
            System.out.printf("* W dniu %d: \n", dzien+1);
            System.out.printf("  Saldo to: %.2f\n",  saldo[dzien]);
        }
    }
}
