import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.HashMap;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/** Dilempar ketika HashMap.get(k) bernilai null (kata tidak ada di kamus). */
class KataTidakDitemukanException extends Exception {
    public KataTidakDitemukanException() {
        super("Kata tidak ada di kamus");
    }
}

/**
 * Kamus Mini (Inggris -> Indonesia) - tampilan mengikuti contoh pada modul HashMap.
 * Kelompok : (isi nama anggota kelompok)
 * Jalankan : javac KamusMini.java   lalu   java KamusMini
 */
public class KamusMini extends JFrame {

    // HashMap: key = kata Inggris, value = arti Indonesia
    private final HashMap<String, String> kamus = new HashMap<>();

    private final JTextField fieldKata = new JTextField(14);
    private final JTextField fieldTerjemahan = new JTextField(14);

    public KamusMini() {
        super("Kamus Mini");
        isiKamus();
        buatTampilan();
    }

    // 139 kosakata Inggris -> Indonesia
    private void isiKamus() {
        String[][] data = {
                {"apple", "apel"}, {"book", "buku"}, {"water", "air"}, {"fire", "api"},
                {"house", "rumah"}, {"car", "mobil"}, {"dog", "anjing"}, {"cat", "kucing"},
                {"bird", "burung"}, {"fish", "ikan"}, {"sun", "matahari"}, {"moon", "bulan"},
                {"star", "bintang"}, {"sky", "langit"}, {"earth", "bumi"}, {"tree", "pohon"},
                {"flower", "bunga"}, {"river", "sungai"}, {"mountain", "gunung"}, {"sea", "laut"},
                {"rain", "hujan"}, {"wind", "angin"}, {"food", "makanan"}, {"rice", "nasi; beras"},
                {"bread", "roti"}, {"milk", "susu"}, {"egg", "telur"}, {"meat", "daging"},
                {"fruit", "buah"}, {"vegetable", "sayur"}, {"sugar", "gula"}, {"salt", "garam"},
                {"coffee", "kopi"}, {"tea", "teh"}, {"school", "sekolah"}, {"teacher", "guru"},
                {"student", "siswa; mahasiswa"}, {"friend", "teman; sahabat"}, {"family", "keluarga"}, {"mother", "ibu"},
                {"father", "ayah"}, {"brother", "saudara laki-laki"}, {"sister", "saudara perempuan"}, {"child", "anak"},
                {"man", "pria; laki-laki"}, {"woman", "wanita; perempuan"}, {"people", "orang"}, {"name", "nama"},
                {"day", "hari"}, {"night", "malam"}, {"morning", "pagi"}, {"afternoon", "sore; siang"},
                {"week", "minggu; pekan"}, {"month", "bulan"}, {"year", "tahun"}, {"time", "waktu"},
                {"today", "hari ini"}, {"tomorrow", "besok"}, {"yesterday", "kemarin"}, {"big", "besar"},
                {"small", "kecil"}, {"long", "panjang; lama"}, {"short", "pendek"}, {"tall", "tinggi"},
                {"fast", "cepat"}, {"slow", "lambat"}, {"hot", "panas"}, {"cold", "dingin"},
                {"new", "baru"}, {"old", "lama; tua"}, {"good", "baik; bagus"}, {"bad", "buruk; jelek"},
                {"beautiful", "indah; cantik"}, {"ugly", "jelek; buruk rupa"}, {"happy", "bahagia; senang"}, {"sad", "sedih"},
                {"angry", "marah"}, {"tired", "lelah; capek"}, {"hungry", "lapar"}, {"thirsty", "haus"},
                {"easy", "mudah"}, {"difficult", "sulit; susah"}, {"red", "merah"}, {"blue", "biru"},
                {"green", "hijau"}, {"yellow", "kuning"}, {"black", "hitam"}, {"white", "putih"},
                {"one", "satu"}, {"two", "dua"}, {"three", "tiga"}, {"four", "empat"},
                {"five", "lima"}, {"six", "enam"}, {"seven", "tujuh"}, {"eight", "delapan"},
                {"nine", "sembilan"}, {"ten", "sepuluh"}, {"eat", "makan"}, {"drink", "minum"},
                {"sleep", "tidur"}, {"walk", "berjalan"}, {"run", "berlari; menjalankan"}, {"read", "membaca"},
                {"write", "menulis"}, {"speak", "berbicara; berbahasa"}, {"listen", "mendengarkan"}, {"see", "melihat"},
                {"come", "datang"}, {"go", "pergi"}, {"buy", "membeli"}, {"sell", "menjual"},
                {"open", "membuka; terbuka"}, {"close", "menutup; dekat"}, {"love", "cinta; mencintai"}, {"help", "membantu; bantuan"},
                {"work", "bekerja; pekerjaan"}, {"play", "bermain; memainkan"}, {"study", "belajar; mempelajari"}, {"computer", "komputer"},
                {"phone", "telepon; ponsel"}, {"money", "uang"}, {"city", "kota"}, {"road", "jalan"},
                {"market", "pasar"}, {"hospital", "rumah sakit"}, {"doctor", "dokter"}, {"window", "jendela"},
                {"door", "pintu"}, {"table", "meja"}, {"chair", "kursi"}, {"bed", "tempat tidur"},
                {"room", "kamar; ruangan"}, {"shoes", "sepatu"}, {"shirt", "kemeja; baju"}, {"hat", "topi"},
                {"bag", "tas"}, {"pen", "pena; bolpoin"}, {"paper", "kertas"}
        };
        for (String[] pasangan : data) {
            kamus.put(pasangan[0], pasangan[1]);          // HashMap.put(key, value)
        }
    }

    // Mencari arti kata. Bila get(k) bernilai null -> lempar exception.
    public String terjemahkan(String masukan) throws KataTidakDitemukanException {
        if (masukan == null || masukan.trim().isEmpty()) {
            throw new IllegalArgumentException("Silakan isi kolom Kata terlebih dahulu.");
        }
        String arti = kamus.get(masukan.trim().toLowerCase());   // HashMap.get(k)
        if (arti == null) {
            throw new KataTidakDitemukanException();
        }
        return arti;
    }

    private void buatTampilan() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(197, 202, 216));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 6, 8, 6);

        JLabel judul = new JLabel("Kamus Mini");
        judul.setFont(new Font("SansSerif", Font.PLAIN, 24));
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        panel.add(judul, c);

        c.gridwidth = 1;
        c.anchor = GridBagConstraints.WEST;
        c.gridx = 0; c.gridy = 1;
        panel.add(new JLabel("Kata"), c);
        c.gridx = 1;
        panel.add(fieldKata, c);

        c.gridx = 0; c.gridy = 2;
        panel.add(new JLabel("Terjemahan"), c);
        fieldTerjemahan.setEditable(false);
        c.gridx = 1;
        panel.add(fieldTerjemahan, c);

        JButton tombol = new JButton("Terjemahkan");
        c.gridx = 1; c.gridy = 3;
        panel.add(tombol, c);

        tombol.addActionListener(e -> prosesTerjemah());
        fieldKata.addActionListener(e -> prosesTerjemah());     // tekan Enter

        setContentPane(panel);
        pack();
        setSize(420, 300);
        setLocationRelativeTo(null);
    }

    private void prosesTerjemah() {
        try {
            fieldTerjemahan.setText(terjemahkan(fieldKata.getText()));
        } catch (KataTidakDitemukanException ex) {
            fieldTerjemahan.setText("");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Peringatan", JOptionPane.WARNING_MESSAGE);   // "Kata tidak ada di kamus"
        } catch (IllegalArgumentException ex) {
            fieldTerjemahan.setText("");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KamusMini().setVisible(true));
    }
}