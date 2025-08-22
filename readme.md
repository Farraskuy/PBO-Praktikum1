# Praktikum 1 - Dasar-Dasar Java

Repositori ini berisi solusi untuk Praktikum 1 mata kuliah Pemrograman Berorientasi Objek, yang berfokus pada dasar-dasar Java dan tipe data.

## Struktur Direktori
```
Praktikum-1/
├── Soal1/         # Program Pencocokan Tipe Data
├── Soal2/         # Implementasi Konstanta
├── Soal3/         # Operasi Bilangan Pecahan
├── Soal3-Part1/   # Operasi Byte
├── Soal4/         # Konversi Tipe Data
└── Soal5/         # Operasi String
```


## Cara Menjalankan
Setiap program dapat dikompilasi dan dijalankan menggunakan:
```bash
javac <namafile>.java
java <namaclass>
```

Contoh:
```bash
javac Soal1/Main.java
java Soal1.Main
```

atau dengan git bash

```bash
javac <namafile>.java && java <namaclass>
```

Contoh:
```bash
javac Soal1/Main.java && java Soal1.Main
```

## Deskripsi Program

### Soal1 - Pencocokan Tipe Data
- File: [`Main.java`](Soal1/Main.java)
- Deskripsi: Program yang menentukan tipe data Java yang sesuai untuk bilangan yang dimasukkan
- Cara menjalankan:
    ```bash
    #1. jalankan program java
    #2. masukan angka pertama untuk mendefinisikan berapa banyak loop input yang akan dilakukan selanjutnya
    #3. baris selanjutnya masukan nilai angka lalu enter sebanyak angka yang pertama kali diinputkan
    #4. hasil akan di tampilkan jika user telah menginput angka sejumlah inputan yang pertama
    ```
- Fitur:
  - Menerima beberapa input
  - Memeriksa apakah bilangan dapat dimuat dalam: Byte, Short, Integer, Long
  - Menangani input tidak valid dengan pesan kesalahan

### Soal2 - Implementasi Konstanta
- File: 
  - [`Constants.java`](Soal2/Constants.java)
  - [`Constants2.java`](Soal2/Constants2.java)
- Deskripsi: Mendemonstrasikan penggunaan konstanta di Java
- Fitur:
  - Mengkonversi dimensi kertas dari inci ke sentimeter
  - Menunjukkan cara berbeda untuk mendeklarasikan konstanta

### Soal3 - Operasi Bilangan Pecahan
- File: [`FloatingPoint.java`](Soal3/FloatingPoint.java)
- Deskripsi: Mendemonstrasikan pembulatan bilangan pecahan
- Fitur:
  - Menggunakan Math.round() untuk mengkonversi double ke integer
  - Menunjukkan operasi type casting

### Soal3-Part1 - Operasi Byte
- File: [`Soal1.java`](Soal3-Part1/Soal1.java)
- Deskripsi: Menunjukkan aritmatika byte dan overflow
- Fitur:
  - Mendemonstrasikan penjumlahan byte
  - Menunjukkan type casting dengan tipe data byte

### Soal4 - Konversi Tipe Data
- File: [`ConvertDataType.java`](Soal4/ConvertDataType.java)
- Deskripsi: Rangkaian konversi tipe data
- Fitur:
  - Mengkonversi antar berbagai tipe data
  - Menunjukkan implementasi method dengan type casting

### Soal5 - Operasi String
- File: [`Main.java`](Soal5/Main.java)
- Deskripsi: Program manipulasi string
- Cara menggunakan: 
    ```
    #1. jalankan program java
    #2. masukan text pertama lalu enter
    #3. masukan text kedua lalu enter
    #4. maka output akan keluar dengan format
        There are three lines of output:
        - For the first line, sum the lengths of A and B.
        - For the second line, write Yes if A is lexicographically greater than B otherwise print No
          instead.
        - For the third line, capitalize the first letter in both A and and B print them on a single line,
          separated by a space.
    ```
- Fitur:
  - Membandingkan dua string
  - Menghitung total panjang string
  - Mengkapitalisasi huruf pertama kata
  - Menggunakan method String (toLowerCase, compareTo)

## Kontributor
- Nama: Farras Fadhil S
- NIM: 241511010
- Kelas: 2A D3 JTK