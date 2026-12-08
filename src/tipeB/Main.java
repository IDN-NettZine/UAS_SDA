package tipeB;
import java.util.Scanner;

public class Main {

    public static void mergeSort(int data[], int kiri, int kanan) {
        if (kiri < kanan) {
            int tengah = (kiri + kanan) / 2;

            mergeSort(data, kiri, tengah);
            mergeSort(data, tengah + 1, kanan);

            merge(data, kiri, tengah, kanan);
        }
    }

    public static void merge(int data[], int kiri, int tengah, int kanan) {
        int i, j, k;

        int n1 = tengah - kiri + 1;
        int n2 = kanan - tengah;

        int L[] = new int[n1];
        int R[] = new int[n2];

        for (i = 0; i < n1; i++) {
            L[i] = data[kiri + i];
        }

        for (j = 0; j < n2; j++) {
            R[j] = data[tengah + 1 + j];
        }

        i = 0;
        j = 0;
        k = kiri;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                data[k] = L[i];
                i++;
            } else {
                data[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            data[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            data[k] = R[j];
            j++;
            k++;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int data[] = new int[6];

        System.out.println("Masukkan 6 angka:");

        for (int i = 0; i < data.length; i++) {
            System.out.print("Data ke-" + (i + 1) + ": ");
            data[i] = input.nextInt();
        }

        System.out.println("\nData sebelum sorting:");

        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");
        }

        mergeSort(data, 0, data.length - 1);

        System.out.println("\n\nData setelah sorting:");

        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i] + " ");
        }

        input.close();
    }
}
