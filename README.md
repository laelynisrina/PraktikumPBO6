# LATIHAN PEMROGRAMAN BERORIENTASI OBJEK (OOP) — JAVA

## Deskripsi

Proyek ini berisi kumpulan program Java yang mendemonstrasikan konsep utama Pemrograman Berorientasi Objek (OOP), yaitu:

1. Enkapsulasi  
2. Immutability  
3. Inheritance  
4. Abstract Class & Polymorphism  

Program ini terdiri dari dua package utama:

- **enkapsulasi** → fokus pada pengamanan data (private, getter/setter, validasi, immutability).  
- **inheritance** → fokus pada hubungan pewarisan dan abstraksi antar kelas.


## Package: enkapsulasi

### Student & MainStudent
Menunjukkan penerapan enkapsulasi dasar dengan atribut private dan validasi nilai (0–100).  
Setter dan getter digunakan untuk mengontrol akses terhadap data.  
Program juga menangani kesalahan input menggunakan blok `try-catch`.

### Student2 & MainStudent2
Versi lebih aman tanpa setter langsung.  
Nilai hanya dapat diubah melalui metode `addScore()` dan `reduceScore()` agar perubahan tetap terkontrol.

### Team & MainTeam
Mengelola daftar objek `Student` menggunakan `ArrayList`.  
Program menampilkan daftar anggota tim dan memastikan agar list asli tidak bisa dimodifikasi dari luar class melalui penggunaan salinan (defensive copy).

### ImmutableStudent & MainImmutableStudent
Menunjukkan konsep objek yang tidak dapat diubah (immutable).  
Setiap kali nilai ingin diubah, dibuat objek baru alih-alih memodifikasi objek lama.  
Hal ini memastikan data tetap konsisten dan aman dari perubahan tidak terduga.


## Package: inheritance

### Vehicle, Car, Motorcycle, VehicleTest
Menunjukkan konsep inheritance dan overriding.  
Class `Vehicle` menjadi superclass dengan method `start()` yang dioverride oleh `Car` dan `Motorcycle`.  
Setiap kendaraan memiliki perilaku `start()` yang berbeda sesuai jenisnya.

### Account, SavingsAccount, CheckingAccount, Bank
Mendemonstrasikan pewarisan atribut dan method dalam konteks sistem perbankan.  
Class `SavingsAccount` menambahkan fitur bunga (`interestRate`), sedangkan `CheckingAccount` menambahkan fitur `overdraftLimit`.  
Kelas `Bank` menampilkan data seluruh akun dengan format terstruktur.

### Shape, Triangle, Rectangle, Circle, MainShape
Menerapkan **abstract class** dan **polymorphism**.  
Class abstrak `Shape` memiliki method abstrak `area()` yang diimplementasikan secara berbeda pada `Triangle`, `Rectangle`, dan `Circle`.  
Program `MainShape` menunjukkan polimorfisme dengan menghitung total luas berbagai bentuk melalui satu referensi `Shape`.


