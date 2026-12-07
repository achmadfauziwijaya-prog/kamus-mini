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

## Code Full
```java
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashMap;

public class KamusMini extends JFrame {

    static class KataTidakDitemukanException extends Exception {
        public KataTidakDitemukanException(String message) {
            super(message);
        }
    }

    private final HashMap<String, String> kamus = new HashMap<>();

    private final JTextField txtKata = new JTextField();
    private final JTextField txtTerjemahan = new JTextField();
    private final JButton btnTerjemahkan = new JButton("Terjemahkan");

    public KamusMini() {
        isiKamus();
        initUI();
    }

    /** Mengisi HashMap dengan minimal 100 kosakata (key = Inggris, value = Indonesia). */
    private void isiKamus() {
        String[][] data = {
                // Orang & keluarga
                {"mother", "ibu"}, {"father", "ayah"}, {"brother", "saudara laki-laki"},
                {"sister", "saudara perempuan"}, {"child", "anak"}, {"man", "pria"},
                {"woman", "wanita"}, {"boy", "anak laki-laki"}, {"girl", "anak perempuan"},
                {"friend", "teman"}, {"family", "keluarga"}, {"teacher", "guru"},
                {"student", "siswa"}, {"name", "nama"},
                // Hewan
                {"dog", "anjing"}, {"cat", "kucing"}, {"bird", "burung"}, {"fish", "ikan"},
                {"horse", "kuda"}, {"cow", "sapi"}, {"chicken", "ayam"},
                // Makanan & minuman
                {"rice", "nasi"}, {"bread", "roti"}, {"milk", "susu"}, {"egg", "telur"},
                {"meat", "daging"}, {"fruit", "buah"}, {"vegetable", "sayur"},
                {"sugar", "gula"}, {"salt", "garam"}, {"coffee", "kopi"}, {"tea", "teh"},
                {"apple", "apel"}, {"water", "air"},
                // Alam
                {"fire", "api"}, {"sun", "matahari"}, {"moon", "bulan"}, {"star", "bintang"},
                {"sky", "langit"}, {"cloud", "awan"}, {"rain", "hujan"}, {"wind", "angin"},
                {"mountain", "gunung"}, {"river", "sungai"}, {"sea", "laut"},
                {"beach", "pantai"}, {"forest", "hutan"}, {"tree", "pohon"},
                {"flower", "bunga"}, {"grass", "rumput"}, {"stone", "batu"},
                // Tempat & benda
                {"house", "rumah"}, {"school", "sekolah"}, {"road", "jalan"}, {"city", "kota"},
                {"village", "desa"}, {"country", "negara"}, {"world", "dunia"},
                {"car", "mobil"}, {"bicycle", "sepeda"}, {"book", "buku"},
                {"computer", "komputer"}, {"phone", "telepon"}, {"table", "meja"},
                {"chair", "kursi"}, {"door", "pintu"}, {"window", "jendela"},
                {"money", "uang"},
                // Waktu
                {"time", "waktu"}, {"day", "hari"}, {"night", "malam"}, {"morning", "pagi"},
                {"afternoon", "sore"}, {"week", "minggu"}, {"month", "bulan"},
                {"year", "tahun"}, {"today", "hari ini"}, {"tomorrow", "besok"},
                {"yesterday", "kemarin"},
                // Sifat
                {"big", "besar"}, {"small", "kecil"}, {"long", "panjang"}, {"short", "pendek"},
                {"tall", "tinggi"}, {"new", "baru"}, {"old", "tua"}, {"good", "baik"},
                {"bad", "buruk"}, {"beautiful", "cantik"}, {"ugly", "jelek"},
                {"hot", "panas"}, {"cold", "dingin"}, {"fast", "cepat"}, {"slow", "lambat"},
                {"easy", "mudah"}, {"difficult", "sulit"}, {"happy", "senang"},
                {"sad", "sedih"}, {"angry", "marah"}, {"tired", "lelah"},
                {"hungry", "lapar"}, {"thirsty", "haus"},
                // Warna
                {"red", "merah"}, {"blue", "biru"}, {"green", "hijau"}, {"yellow", "kuning"},
                {"black", "hitam"}, {"white", "putih"},
                // Kata kerja
                {"eat", "makan"}, {"drink", "minum"}, {"sleep", "tidur"}, {"walk", "berjalan"},
                {"run", "berlari"}, {"read", "membaca"}, {"write", "menulis"},
                {"speak", "berbicara"}, {"listen", "mendengarkan"}, {"see", "melihat"},
                {"learn", "belajar"}, {"teach", "mengajar"}, {"work", "bekerja"},
                {"play", "bermain"}, {"buy", "membeli"}, {"sell", "menjual"},
                {"open", "membuka"}, {"close", "menutup"}, {"love", "cinta"}
        };

        for (String[] pasangan : data) {
            kamus.put(pasangan[0], pasangan[1]);   // put(key, value)
        }
    }

    private String cariTerjemahan(String kata) throws KataTidakDitemukanException {
        String hasil = kamus.get(kata.trim().toLowerCase());   // get(k)
        if (hasil == null) {
            throw new KataTidakDitemukanException("Kata tidak ada di kamus");
        }
        return hasil;
    }

    private void prosesTerjemah() {
        String kata = txtKata.getText();
        if (kata.trim().isEmpty()) {
            txtTerjemahan.setText("");
            JOptionPane.showMessageDialog(this, "Silakan masukkan kata terlebih dahulu.",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            txtTerjemahan.setText(cariTerjemahan(kata));
        } catch (KataTidakDitemukanException ex) {
            txtTerjemahan.setText("");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void initUI() {
        setTitle("Kamus Mini");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(195, 202, 217));
        root.setBorder(BorderFactory.createEmptyBorder(20, 25, 15, 25));

        // Judul
        JLabel judul = new JLabel("Kamus Mini", SwingConstants.CENTER);
        judul.setFont(new Font("SansSerif", Font.PLAIN, 26));
        root.add(judul, BorderLayout.NORTH);

        // Form
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 5, 10, 5);
        c.fill = GridBagConstraints.HORIZONTAL;

        Font font = new Font("SansSerif", Font.PLAIN, 15);

        c.gridx = 0; c.gridy = 0; c.weightx = 0;
        JLabel lblKata = new JLabel("Kata");
        lblKata.setFont(font);
        form.add(lblKata, c);

        c.gridx = 1; c.weightx = 1;
        txtKata.setFont(font);
        txtKata.setPreferredSize(new Dimension(180, 30));
        form.add(txtKata, c);

        c.gridx = 0; c.gridy = 1; c.weightx = 0;
        JLabel lblTerjemahan = new JLabel("Terjemahan");
        lblTerjemahan.setFont(font);
        form.add(lblTerjemahan, c);

        c.gridx = 1; c.weightx = 1;
        txtTerjemahan.setFont(font);
        txtTerjemahan.setEditable(false);
        txtTerjemahan.setPreferredSize(new Dimension(180, 30));
        form.add(txtTerjemahan, c);

        c.gridx = 1; c.gridy = 2; c.fill = GridBagConstraints.NONE;
        c.anchor = GridBagConstraints.WEST;
        form.add(btnTerjemahkan, c);

        JPanel tengah = new JPanel(new BorderLayout());
        tengah.setOpaque(false);
        tengah.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));
        tengah.add(form, BorderLayout.NORTH);
        root.add(tengah, BorderLayout.CENTER);

        // Footer
        JLabel footer = new JLabel("Copyright by UMM 2026 | Jumlah kosakata: " + kamus.size(),
                SwingConstants.CENTER);
        footer.setFont(new Font("SansSerif", Font.PLAIN, 12));
        root.add(footer, BorderLayout.SOUTH);

        setContentPane(root);

        // Event: klik tombol dan tekan Enter
        btnTerjemahkan.addActionListener(e -> prosesTerjemah());
        txtKata.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    prosesTerjemah();
                }
            }
        });
    }

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--count")) {   // untuk pengecekan jumlah kosakata
            System.out.println(new KamusMini().kamus.size());
            return;
        }
        SwingUtilities.invokeLater(() -> new KamusMini().setVisible(true));
    }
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
