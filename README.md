# Kamus Mini (Inggris → Indonesia)

Tugas Mata Kuliah **Struktur Data** – Topik *HashMap*
Program Studi Informatika, Fakultas Teknik, Universitas Muhammadiyah Malang

## Anggota Kelompok

| No | Nama | NIM |
|----|------|-----|
| 1  | (isi nama) | (isi NIM) |
| 2  | (isi nama) | (isi NIM) |
| 3  | (isi nama) | (isi NIM) |

## Deskripsi

Kamus Mini adalah aplikasi GUI Java (Swing) untuk menerjemahkan kata dari bahasa Inggris ke bahasa Indonesia. Data kosakata disimpan di `java.util.HashMap<String, String>` dengan **key** = kata Inggris dan **value** = terjemahan Indonesia, sehingga pencarian berjalan dengan waktu rata-rata **O(1)**.

## Fitur

1. **Pencarian kata via GUI** – ketik kata pada kolom *Kata*, lalu klik tombol **Terjemahkan** atau tekan **Enter**. Hasil tampil di kolom *Terjemahan*.
2. **Minimal 100 kosakata** – tersedia **127 kosakata** (keluarga, hewan, makanan, alam, benda, waktu, sifat, warna, dan kata kerja).
3. **Penanganan Exception** – jika `get(k)` bernilai `null`, program melempar `KataTidakDitemukanException` dan menampilkan peringatan **"Kata tidak ada di kamus"**.
4. **Tidak peka huruf besar/kecil** – input diubah ke huruf kecil dan spasi di tepi dihapus (`"School "` tetap menemukan `school`).
5. **Validasi input kosong** – muncul peringatan jika kolom *Kata* belum diisi.

## Screenshot

### Tampilan awal
![Tampilan awal](screenshots/01-tampilan-awal.png)

### Hasil terjemahan (contoh: `school` → `sekolah`)
![Hasil terjemahan](screenshots/02-hasil-terjemahan.png)

### Kata tidak ditemukan (contoh: `laptop`)
![Kata tidak ada](screenshots/03-kata-tidak-ada.png)

> Catatan: screenshot 02 dan 03 diambil sendiri saat menjalankan program (lihat bagian "Cara Menjalankan").

## Cara Menjalankan

Prasyarat: JDK 8 atau lebih baru.

```bash
javac KamusMini.java
java KamusMini
```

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
├── KamusMini.java
├── README.md
└── screenshots/
    ├── 01-tampilan-awal.png
    ├── 02-hasil-terjemahan.png
    └── 03-kata-tidak-ada.png
```
