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