package latihan.arrays;

import java.util.Scanner;

public class Tertinggi {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Masukkan Index Array: ");
        int n = in.nextInt();
        int[] array = new int[n];

        for(int i = 0; i < n; i++){
            array[i] = in.nextInt();
        }

        
    }
}
