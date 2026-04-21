package latihan.arrays;
import java.util.Scanner;

public class Soal2_MinMax {

    static void cariMinMax(int[] data, int N) {
        int min = data[0];
        int max = data[0];

        for (int i = 1; i < N; i++) {
            if (data[i] < min) min = data[i];
            if (data[i] > max) max = data[i];
        }

        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah data: ");
        int N = sc.nextInt();

        int[] data = new int[N];
        System.out.println("Masukkan nilai:");
        for (int i = 0; i < N; i++) {
            data[i] = sc.nextInt();
        }

        cariMinMax(data, N);
        sc.close();
    }
}
