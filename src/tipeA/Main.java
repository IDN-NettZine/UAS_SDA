package tipeA;
import java.util.Scanner;

class Node {
    int data;
    Node next;
    Node prev;

    public Node(int dt) {
        data = dt;
        next = this;
        prev = this;
    }
}

class DLLC {
    Node head;

    public DLLC() {
        head = null;
    }

    public void insertBelakang(int dt) {
        Node baru = new Node(dt);
        Node bantu;

        if (head == null) {
            head = baru;
        } else {
            bantu = head.prev;

            bantu.next = baru;
            baru.prev = bantu;

            baru.next = head;
            head.prev = baru;
        }
    }

    public void insertTengah(int dt, int posisi) {
        Node baru = new Node(dt);
        Node bantu;

        bantu = head;

        for (int i = 1; i < posisi - 1; i++) {
            bantu = bantu.next;
        }

        baru.next = bantu.next;
        baru.prev = bantu;

        bantu.next.prev = baru;
        bantu.next = baru;
    }

    public void tampil() {
        Node bantu;

        bantu = head;

        if (head == null) {
            System.out.println("Linked List kosong");
        } else {
            do {
                System.out.print(bantu.data + " ");
                bantu = bantu.next;
            } while (bantu != head);

            System.out.println();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        DLLC list = new DLLC();

        int jumlah, data, posisi;

        System.out.print("Jumlah data: ");
        jumlah = input.nextInt();

        for (int i = 1; i <= jumlah; i++) {
            System.out.print("Data ke-" + i + ": ");
            data = input.nextInt();

            list.insertBelakang(data);
        }

        System.out.println("\nData sebelum insert:");
        list.tampil();

        System.out.print("\nData yang ingin disisipkan: ");
        data = input.nextInt();

        System.out.print("Posisi penyisipan: ");
        posisi = input.nextInt();

        if (posisi >= 2 && posisi <= jumlah) {
            list.insertTengah(data, posisi);

            System.out.println("\nData setelah insert:");
            list.tampil();
        } else {
            System.out.println("Posisi harus di tengah list");
        }

        input.close();
    }
}
