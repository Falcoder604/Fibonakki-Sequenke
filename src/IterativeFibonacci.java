import java.util.Scanner;

/**
 * IterativeFibonacci iteroi annettuun lukuun n asti, ja palauttaa siihen asti
 * tuotetun iteroinnin tuloksen. Ensimmäinen vaihe on aina 1 + 1, joten
 * @pre n kuuluu luonn. kok.lukuihin
 * @post RESULT = Integer >= 0
 */
public class IterativeFibonacci {
    public static int iterativeFibonacci(int n) {
        Scanner lukija = new Scanner(System.in);
        System.out.println("Annettu luku oli " + n + ", joten Fibonaccin summa " + n + ":n operaation jälkeen on...");
        int current = 1;
        int next = 1;
        for(int i = 0; i < n; i++) {
            int sum = current + next;
            current = next;
            next = sum;
        }
        System.out.println(current);
        return current;
    }
}

// Kun n = 5, niin ohjelma palauttaa 8. Miksi?
// Koska:
// 1. (0 + 1) = 1
// 2. (1 + 1) = 2
// 3. (1 + 2) = 3
// 4. (2 + 3) = 5
// 5. (3 + 5) = 8
// 6. (5 + 8) = 13
// Jokaisella kierroksella iteroidaan siis laskutoimitusta.
// Näin ollen kuudennes lasku antaa 13.

// Mahdollinen  to-do:
// Uusi ohjelma, joka voi laskea summan paremmin (kustannustehokkaammin).
// Siis memoisaatio aiemmasta (= rekursiofunktion optioimointi).
// Nykyinen ohjelma kärsii siitä, että