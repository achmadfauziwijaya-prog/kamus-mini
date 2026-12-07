# Kamus Mini (Inggris → Indonesia)

Tugas Mata Kuliah **Struktur Data** – Topik *HashMap*
Program Studi Informatika, Fakultas Teknik, Universitas Muhammadiyah Malang

## Anggota Kelompok

| No | Nama | NIM |
|----|------|-----|
| 1  | Achmad Fauzi Wijaya  | 202510370110312 |
| 2  | Muhammad Razya Saleh | 202510370110298 |

## Deskripsi

Kamus Mini adalah aplikasi GUI Java (Swing) untuk menerjemahkan kata dari bahasa Inggris ke bahasa Indonesia. Data kosakata disimpan di `java.util.HashMap<String, String>` dengan **key** = kata Inggris dan **value** = terjemahan Indonesia, sehingga pencarian berjalan dengan waktu rata-rata **O(1)**.

## Fitur

### 1. Penerjemahan Inggris → Indonesia
Pengguna mengetik kata bahasa Inggris pada kolom **Kata**, lalu terjemahan bahasa Indonesia muncul di kolom **Terjemahan**. Kolom terjemahan bersifat *read-only*, jadi hasilnya tidak bisa diubah secara tidak sengaja.

### 2. Kosakata Berbasis HashMap
Data kamus disimpan di `HashMap<String, String>` (key = kata Inggris, value = terjemahan Indonesia). Metode `put()` dipakai untuk mengisi data dan `get()` untuk mencari terjemahan, sehingga pencarian berjalan dengan waktu rata-rata **O(1)**.

### 3. Kosakata Lebih dari 100 Kata
Kamus berisi 127 kosakata yang dikelompokkan dalam beberapa kategori:

| Kategori | Contoh |
|----------|--------|
| Orang & keluarga | mother, father, friend, teacher |
| Hewan | dog, cat, bird, fish |
| Makanan & minuman | rice, bread, coffee, water |
| Alam | sun, moon, mountain, river |
| Tempat & benda | house, school, car, book |
| Waktu | day, night, today, tomorrow |
| Sifat | big, small, happy, tired |
| Warna | red, blue, green, white |
| Kata kerja | eat, drink, read, write |

### 4. Pencarian Tidak Sensitif Huruf Besar/Kecil
Input diproses dengan `trim()` dan `toLowerCase()`, jadi `Dog`, `DOG`, dan ` dog ` tetap menghasilkan terjemahan **anjing**.

### 5. Penanganan Kata Tidak Ditemukan (Custom Exception)
Jika kata tidak ada di kamus, program melempar `KataTidakDitemukanException` (custom exception). Pengguna akan melihat dialog peringatan **"Kata tidak ada di kamus"**, dan kolom terjemahan dikosongkan.

### 6. Validasi Input Kosong
Jika pengguna menekan tombol tanpa mengisi kata, muncul dialog peringatan **"Silakan masukkan kata terlebih dahulu."**

### 7. Dua Cara Menerjemahkan
- Klik tombol **Terjemahkan**, atau
- Tekan tombol **Enter** pada keyboard saat kursor berada di kolom Kata.

### 8. Antarmuka GUI Java Swing
Aplikasi dibuat dengan `JFrame` dan menggunakan `BorderLayout` serta `GridBagLayout`. Tampilannya terdiri dari judul, form input, dan footer. Jendela berukuran tetap (420 × 400), muncul di tengah layar, dan tidak bisa di-resize.

### 9. Jumlah Kosakata Otomatis di Footer
Footer menampilkan teks *"Copyright by UMM 2026 | Jumlah kosakata: ..."*. Angkanya diambil otomatis dari `kamus.size()`, jadi ikut berubah jika kosakata ditambah.

### 10. Mode Pengecekan Jumlah Kosakata
Program bisa dijalankan dengan argumen `--count` untuk mencetak jumlah kosakata di konsol tanpa membuka GUI.

## Screenshost

### Tampilan awal
![Tampilan awal](screenshost/01-tampilan-awal.png)

### Hasil terjemahan (contoh: `school` → `sekolah`)
![Hasil terjemahan](screenshost/02-hasil-terjemahan.png)

### Kata tidak ditemukan (contoh: `laptop`)
![Kata tidak ada](screenshost/03-kata-tidak-ada.png)

## Cara Menjalankan

Prasyarat: JDK 8 atau lebih baru.

```bash
# 1. Clone repositori dan masuk ke folder proyek
git clone https://github.com/achmadfauziwijaya-prog/kamus-mini.git
cd kamus-mini/kamus-mini

# 2. Kompilasi
javac -d bin src/KamusMini.java

# 3. Jalankan
java -cp bin KamusMini
```

Untuk mengecek jumlah kosakata tanpa membuka GUI:

```bash
java -cp bin KamusMini --count
```

Alternatif: buka folder `kamus-mini` di IntelliJ IDEA, buka `src/KamusMini.java`, lalu klik **Run**.

## Cuplikan Kode Inti

```java
private final HashMap<String, String> kamus = new HashMap<>();

kamus.put("school", "sekolah");                 // put(k, v)

private String cariTerjemahan(String kata) throws KataTidakDitemukanException {
    String hasil = kamus.get(kata.trim().toLowerCase());   // get(k)
    if (hasil == null) {
        throw new KataTidakDitemukanException("Kata tidak ada di kamus");
    }
    return hasil;
}
```

## Struktur Repository

```
.
├── README.md
├── kamus-mini/
│   └── src/
│       └── KamusMini.java
└── screenshost/
    ├── 01-tampilan-awal.png
    ├── 02-hasil-terjemahan.png
    └── 03-kata-tidak-ada.png
```
