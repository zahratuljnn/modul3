Program ini adalah aplikasi manajemen perpustakaan sederhana yang menerapkan konsep Object-Oriented Programming (OOP) dengan fitur-fitur berikut:
🎯 Komponen Utama:

1. LibraryItem (Abstract Class)

Class dasar untuk semua item perpustakaan
Menyimpan informasi umum: title, author, price
Memiliki method abstract displayInfo()


2. Borrowable (Interface)

Kontrak untuk item yang bisa dipinjam
Mendefinisikan method: borrowItem(), returnItem(), isAvailable()


3. Book (Concrete Class)

Extends LibraryItem dan implements Borrowable
Mengelola data buku: title, author, stock, price
Fitur perhitungan diskon otomatis (15%)
Mengatur peminjaman dan pengembalian buku dengan kontrol stok


4. Member (Class)

Merepresentasikan anggota perpustakaan
Menyimpan data: name, memberId, borrowedBooksCount
Menampilkan informasi member


5. Main (Entry Point)

Demonstrasi penggunaan sistem
Menampilkan info buku dan member
Simulasi proses peminjaman



✨ Fitur Utama:

1. Manajemen stok buku otomatis
2. Perhitungan harga dengan diskon (15%)
3. Sistem peminjaman dan pengembalian
4. Validasi ketersediaan buku
5. Tracking jumlah buku yang dipinjam member

✨ Konsep OOP yang Diterapkan:

1. Inheritance (Book extends LibraryItem)
2. Interface Implementation (Book implements Borrowable)
3. Encapsulation (private attributes with getters/setters)
4. Abstraction (abstract class dan interface)
5. Polymorphism (override methods)

Program ini cocok untuk pembelajaran OOP dan dapat dikembangkan lebih lanjut dengan fitur database, GUI, atau sistem yang lebih kompleks.