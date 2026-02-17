class Node:
    def __init__(self, nim, nama):
        self.nim = nim
        self.nama = nama
        self.next = None

class SinglyLinkedList:
    def __init__(self):
        self.head = None
        self.count = 0  # Variabel count sesuai syarat NB

    # 1. Insert at beginning
    def insert_at_beginning(self, nim, nama):
        new_node = Node(nim, nama)
        new_node.next = self.head
        self.head = new_node
        self.count += 1
        print("Data berhasil ditambahkan di awal.")

    # 2. Insert at given position (1 sampai count+1)
    def insert_at_position(self, nim, nama, pos):
        if pos < 1 or pos > self.count + 1:
            print("Posisi tidak valid!")
            return

        if pos == 1:
            self.insert_at_beginning(nim, nama)
            return

        new_node = Node(nim, nama)
        current = self.head
        for _ in range(pos - 2): # Traverse sampai node sebelum posisi target
            current = current.next
        
        new_node.next = current.next
        current.next = new_node
        self.count += 1
        print(f"Data berhasil ditambahkan di posisi {pos}.")

    # 3. Insert at end
    def insert_at_end(self, nim, nama):
        new_node = Node(nim, nama)
        if not self.head:
            self.head = new_node
        else:
            current = self.head
            while current.next:
                current = current.next
            current.next = new_node
        self.count += 1
        print("Data berhasil ditambahkan di akhir.")

    # 4. Delete from beginning
    def delete_from_beginning(self):
        if not self.head:
            print("List kosong, tidak ada yang dihapus.")
            return
        
        deleted_node = self.head
        self.head = self.head.next
        self.count -= 1
        print(f"Data {deleted_node.nim} berhasil dihapus dari awal.")

    # 5. Delete given position
    def delete_at_position(self, pos):
        if self.count == 0:
            print("List kosong.")
            return
        if pos < 1 or pos > self.count:
            print("Posisi tidak valid!")
            return

        if pos == 1:
            self.delete_from_beginning()
            return

        current = self.head
        for _ in range(pos - 2):
            current = current.next
        
        deleted_node = current.next
        current.next = deleted_node.next
        self.count -= 1
        print(f"Data di posisi {pos} berhasil dihapus.")

    # 6. Delete from end
    def delete_from_end(self):
        if not self.head:
            print("List kosong.")
            return

        if not self.head.next: # Hanya ada 1 node
            self.delete_from_beginning()
            return

        current = self.head
        while current.next.next: # Berhenti di node sebelum terakhir
            current = current.next
        
        deleted_node = current.next
        current.next = None
        self.count -= 1
        print(f"Data {deleted_node.nim} berhasil dihapus dari akhir.")

    # 7. Delete first occurrence (by NIM)
    def delete_by_nim(self, target_nim):
        if not self.head:
            print("List kosong.")
            return

        # Cek jika head adalah targetnya
        if self.head.nim == target_nim:
            self.delete_from_beginning()
            return

        current = self.head
        while current.next:
            if current.next.nim == target_nim:
                deleted_node = current.next
                current.next = deleted_node.next
                self.count -= 1
                print(f"Data dengan NIM {target_nim} berhasil dihapus.")
                return
            current = current.next
        
        print(f"Data dengan NIM {target_nim} tidak ditemukan.")

    # 8. Show data
    def show_data(self):
        if not self.head:
            print("List kosong.")
            return
        
        print(f"\nIsi Linked List (Total: {self.count} data):")
        current = self.head
        while current:
            print(f"[NIM: {current.nim}, Nama: {current.nama}] -> ", end="")
            current = current.next
        print("NULL\n")

def main():
    sll = SinglyLinkedList()
    
    while True:
        print("\n--- MENU LINKED LIST MAHASISWA ---")
        print("1. Insert at beginning")
        print("2. Insert at given position")
        print("3. Insert at end")
        print("4. Delete from beginning")
        print("5. Delete given position")
        print("6. Delete from end")
        print("7. Delete first occurrence (by NIM)")
        print("8. Show data")
        print("9. Exit")
        
        pilihan = input("Pilih menu (1-9): ")

        if pilihan == '1':
            nim = input("Masukkan NIM: ")
            nama = input("Masukkan Nama: ")
            sll.insert_at_beginning(nim, nama)
        elif pilihan == '2':
            nim = input("Masukkan NIM: ")
            nama = input("Masukkan Nama: ")
            try:
                pos = int(input("Masukkan Posisi: "))
                sll.insert_at_position(nim, nama, pos)
            except ValueError:
                print("Posisi harus angka!")
        elif pilihan == '3':
            nim = input("Masukkan NIM: ")
            nama = input("Masukkan Nama: ")
            sll.insert_at_end(nim, nama)
        elif pilihan == '4':
            sll.delete_from_beginning()
        elif pilihan == '5':
            try:
                pos = int(input("Masukkan Posisi: "))
                sll.delete_at_position(pos)
            except ValueError:
                print("Posisi harus angka!")
        elif pilihan == '6':
            sll.delete_from_end()
        elif pilihan == '7':
            nim = input("Masukkan NIM yang akan dihapus: ")
            sll.delete_by_nim(nim)
        elif pilihan == '8':
            sll.show_data()
        elif pilihan == '9':
            print("Program selesai.")
            break
        else:
            print("Pilihan tidak valid.")

if __name__ == "__main__":
    main()
