import java.util.Scanner;

class Node {
    String nim;
    String nama;
    Node next;

    public Node(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.next = null;
    }
}

class SinglyLinkedList {
    Node head;
    int count; // Variabel count sesuai syarat NB

    public SinglyLinkedList() {
        this.head = null;
        this.count = 0;
    }

    // 1. Insert at beginning
    public void insertAtBeginning(String nim, String nama) {
        Node newNode = new Node(nim, nama);
        newNode.next = head;
        head = newNode;
        count++;
        System.out.println("Data berhasil ditambahkan di awal.");
    }

    // 2. Insert at given position
    public void insertAtPosition(String nim, String nama, int pos) {
        if (pos < 1 || pos > count + 1) {
            System.out.println("Posisi tidak valid!");
            return;
        }

        if (pos == 1) {
            insertAtBeginning(nim, nama);
            return;
        }

        Node newNode = new Node(nim, nama);
        Node current = head;
        for (int i = 1; i < pos - 1; i++) {
            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;
        count++;
        System.out.println("Data berhasil ditambahkan di posisi " + pos + ".");
    }

    // 3. Insert at end
    public void insertAtEnd(String nim, String nama) {
        Node newNode = new Node(nim, nama);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        count++;
        System.out.println("Data berhasil ditambahkan di akhir.");
    }

    // 4. Delete from beginning
    public void deleteFromBeginning() {
        if (head == null) {
            System.out.println("List kosong.");
            return;
        }
        System.out.println("Data " + head.nim + " berhasil dihapus dari awal.");
        head = head.next;
        count--;
    }

    // 5. Delete given position
    public void deleteAtPosition(int pos) {
        if (count == 0) {
            System.out.println("List kosong.");
            return;
        }
        if (pos < 1 || pos > count) {
            System.out.println("Posisi tidak valid!");
            return;
        }

        if (pos == 1) {
            deleteFromBeginning();
            return;
        }

        Node current = head;
        for (int i = 1; i < pos - 1; i++) {
            current = current.next;
        }

        current.next = current.next.next;
        count--;
        System.out.println("Data di posisi " + pos + " berhasil dihapus.");
    }

    // 6. Delete from end
    public void deleteFromEnd() {
        if (head == null) {
            System.out.println("List kosong.");
            return;
        }

        if (head.next == null) {
            deleteFromBeginning();
            return;
        }

        Node current = head;
        while (current.next.next != null) {
            current = current.next;
        }
        
        System.out.println("Data " + current.next.nim + " berhasil dihapus dari akhir.");
        current.next = null;
        count--;
    }

    // 7. Delete first occurrence (by NIM)
    public void deleteByNim(String targetNim) {
        if (head == null) {
            System.out.println("List kosong.");
            return;
        }

        if (head.nim.equals(targetNim)) {
            deleteFromBeginning();
            return;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.nim.equals(targetNim)) {
                current.next = current.next.next;
                count--;
                System.out.println("Data dengan NIM " + targetNim + " berhasil dihapus.");
                return;
            }
            current = current.next;
        }
        System.out.println("Data dengan NIM " + targetNim + " tidak ditemukan.");
    }

    // 8. Show data
    public void showData() {
        if (head == null) {
            System.out.println("List kosong.");
            return;
        }

        System.out.println("\nIsi Linked List (Total: " + count + " data):");
        Node current = head;
        while (current != null) {
            System.out.print("[NIM: " + current.nim + ", Nama: " + current.nama + "] -> ");
            current = current.next;
        }
        System.out.println("NULL\n");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SinglyLinkedList sll = new SinglyLinkedList();
        String nim, nama;
        int pilihan, pos;

        while (true) {
            System.out.println("\n--- MENU LINKED LIST MAHASISWA ---");
            System.out.println("1. Insert at beginning");
            System.out.println("2. Insert at given position");
            System.out.println("3. Insert at end");
            System.out.println("4. Delete from beginning");
            System.out.println("5. Delete given position");
            System.out.println("6. Delete from end");
            System.out.println("7. Delete first occurrence (by NIM)");
            System.out.println("8. Show data");
            System.out.println("9. Exit");
            System.out.print("Pilih menu (1-9): ");

            if (scanner.hasNextInt()) {
                pilihan = scanner.nextInt();
                scanner.nextLine(); // Consume newline
            } else {
                System.out.println("Input harus angka!");
                scanner.next(); // Clear invalid input
                continue;
            }

            if (pilihan == 9) {
                System.out.println("Program selesai.");
                break;
            }

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan NIM: ");
                    nim = scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    nama = scanner.nextLine();
                    sll.insertAtBeginning(nim, nama);
                    break;
                case 2:
                    System.out.print("Masukkan NIM: ");
                    nim = scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    nama = scanner.nextLine();
                    System.out.print("Masukkan Posisi: ");
                    pos = scanner.nextInt();
                    sll.insertAtPosition(nim, nama, pos);
                    break;
                case 3:
                    System.out.print("Masukkan NIM: ");
                    nim = scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    nama = scanner.nextLine();
                    sll.insertAtEnd(nim, nama);
                    break;
                case 4:
                    sll.deleteFromBeginning();
                    break;
                case 5:
                    System.out.print("Masukkan Posisi: ");
                    pos = scanner.nextInt();
                    sll.deleteAtPosition(pos);
                    break;
                case 6:
                    sll.deleteFromEnd();
                    break;
                case 7:
                    System.out.print("Masukkan NIM yang akan dihapus: ");
                    nim = scanner.nextLine();
                    sll.deleteByNim(nim);
                    break;
                case 8:
                    sll.showData();
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        scanner.close();
    }
}
