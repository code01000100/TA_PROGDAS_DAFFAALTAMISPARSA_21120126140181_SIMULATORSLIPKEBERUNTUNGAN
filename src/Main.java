// Ini bagian import komponen GUI, layout, warna, ArrayList, dan Random untuk Modul 1 Variabel/Koleksi dan Modul 8 GUI Programming
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

// Ini class Main turunan JFrame dan ini atribut komponen GUI, random, serta riwayat untuk Modul 1 Variabel, Modul 5 OOP dan Modul 8 GUI Programming
public class Main extends JFrame {
    private JTextField txtNama;
    private JTextArea areaHasil;
    private JTextArea areaRiwayat;
    private JLabel lblStatus;
    private JButton btnTarik;

    private Random random = new Random();
    private ArrayList<String> riwayat = new ArrayList<>();

    // Ini konstruktor Main untuk mengatur judul, ukuran, dan posisi jendela pada Modul 5 Constructor dan Modul 8 GUI Programming
    public Main() {
        setTitle("Slip Keberuntungan");
        setSize(470, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Ini panel utama untuk menampung seluruh bagian layar pada Modul 8 GUI Programming
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(16, 16, 16, 16));
        panel.setBackground(new Color(246, 242, 234));

        // Ini panel atas untuk judul, kolom input nama, dan tombol tarik slip pada Modul 8 GUI Programming
        JPanel panelAtas = new JPanel(new GridLayout(3, 1, 8, 8));
        panelAtas.setOpaque(false);

        JLabel lblJudul = new JLabel("SLIP KEBERUNTUNGAN", SwingConstants.CENTER);
        lblJudul.setFont(new Font("Serif", Font.BOLD, 22));
        lblJudul.setForeground(new Color(120, 32, 24));

        JPanel panelInput = new JPanel(new BorderLayout(8, 5));
        panelInput.setOpaque(false);
        JLabel lblNama = new JLabel("Nama: ");
        lblNama.setFont(new Font("SansSerif", Font.BOLD, 13));
        txtNama = new JTextField();
        txtNama.setFont(new Font("SansSerif", Font.PLAIN, 13));
        txtNama.setMargin(new Insets(4, 8, 4, 8));
        panelInput.add(lblNama, BorderLayout.WEST);
        panelInput.add(txtNama, BorderLayout.CENTER);

        btnTarik = new JButton("Tarik Slip Keberuntungan");
        btnTarik.setFont(new Font("SansSerif", Font.BOLD, 13));
        btnTarik.setBackground(new Color(155, 44, 34));
        btnTarik.setForeground(Color.WHITE);
        btnTarik.setFocusPainted(false);

        panelAtas.add(lblJudul);
        panelAtas.add(panelInput);
        panelAtas.add(btnTarik);

        // Ini panel tengah untuk banner status dan area hasil slip yang diberi styling pada Modul 8 GUI Programming
        JPanel panelTengah = new JPanel(new BorderLayout(6, 6));
        panelTengah.setOpaque(false);

        lblStatus = new JLabel("Masukkan nama lalu klik tombol", SwingConstants.CENTER);
        lblStatus.setOpaque(true);
        lblStatus.setBackground(new Color(224, 219, 208));
        lblStatus.setForeground(new Color(45, 45, 45));
        lblStatus.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblStatus.setBorder(new EmptyBorder(8, 10, 8, 10));

        areaHasil = new JTextArea(8, 30);
        areaHasil.setEditable(false);
        areaHasil.setLineWrap(true);
        areaHasil.setWrapStyleWord(true);
        areaHasil.setFont(new Font("Monospaced", Font.PLAIN, 13));
        areaHasil.setBackground(new Color(255, 253, 248));
        areaHasil.setForeground(new Color(33, 37, 41));
        areaHasil.setMargin(new Insets(12, 14, 12, 14));

        JScrollPane scrollHasil = new JScrollPane(areaHasil);
        scrollHasil.setBorder(BorderFactory.createLineBorder(new Color(185, 175, 158), 1));

        panelTengah.add(lblStatus, BorderLayout.NORTH);
        panelTengah.add(scrollHasil, BorderLayout.CENTER);

        // Ini panel bawah untuk label dan area riwayat penarikan yang diberi styling pada Modul 8 GUI Programming
        JPanel panelBawah = new JPanel(new BorderLayout(6, 6));
        panelBawah.setOpaque(false);

        JLabel lblRiwayat = new JLabel("Riwayat Penarikan:");
        lblRiwayat.setFont(new Font("SansSerif", Font.BOLD, 13));
        lblRiwayat.setForeground(new Color(60, 55, 48));

        areaRiwayat = new JTextArea(5, 30);
        areaRiwayat.setEditable(false);
        areaRiwayat.setLineWrap(true);
        areaRiwayat.setWrapStyleWord(true);
        areaRiwayat.setFont(new Font("SansSerif", Font.PLAIN, 12));
        areaRiwayat.setBackground(new Color(239, 235, 226));
        areaRiwayat.setForeground(new Color(45, 50, 55));
        areaRiwayat.setMargin(new Insets(10, 12, 10, 12));
        areaRiwayat.setText("Belum ada riwayat penarikan.");

        JScrollPane scrollRiwayat = new JScrollPane(areaRiwayat);
        scrollRiwayat.setBorder(BorderFactory.createLineBorder(new Color(185, 175, 158), 1));

        panelBawah.add(lblRiwayat, BorderLayout.NORTH);
        panelBawah.add(scrollRiwayat, BorderLayout.CENTER);

        // Ini untuk menempelkan panel ke frame dan ini listener untuk memanggil tarikSlip saat tombol diklik pada Modul 8 GUI dan Event Handling
        panel.add(panelAtas, BorderLayout.NORTH);
        panel.add(panelTengah, BorderLayout.CENTER);
        panel.add(panelBawah, BorderLayout.SOUTH);
        add(panel);

        btnTarik.addActionListener(e -> tarikSlip());
    }

    // Ini method tarikSlip untuk cek nama kosong, validasi huruf, acak angka 1-100, dan membuat objek slip pada Modul 1 Variabel, Modul 2 Pengkondisian, Modul 4 Method, Modul 5 OOP dan Modul 8 GUI
    private void tarikSlip() {
        String nama = txtNama.getText().trim();

        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama tidak boleh kosong!");
            return;
        }

        // Ini untuk memastikan nama hanya berisi huruf dan spasi tanpa angka atau simbol pada Modul 2 Pengkondisian
        if (!nama.matches("[a-zA-Z ]+")) {
            JOptionPane.showMessageDialog(this, "Nama tidak boleh mengandung angka atau simbol!");
            return;
        }

        int angka = random.nextInt(100) + 1;
        SlipKeberuntungan slip = new SlipKeberuntungan(nama);
        areaHasil.setText(slip.buatPesanSlip(angka));

        // Ini untuk memilih grup warna dan ini switch untuk mengubah tampilan banner status pada Modul 2 Pengkondisian dan Modul 8 GUI
        int grup = (angka >= 65) ? 1 : (angka >= 25) ? 2 : 3;
        switch (grup) {
            case 1:
                lblStatus.setBackground(new Color(200, 236, 204));
                lblStatus.setForeground(new Color(24, 90, 36));
                lblStatus.setText("Status: Beruntung");
                break;
            case 2:
                lblStatus.setBackground(new Color(255, 236, 179));
                lblStatus.setForeground(new Color(122, 78, 0));
                lblStatus.setText("Status: Cukup");
                break;
            default:
                lblStatus.setBackground(new Color(255, 205, 210));
                lblStatus.setForeground(new Color(140, 24, 34));
                lblStatus.setText("Status: Perlu Hati-Hati");
                break;
        }

        // Ini untuk menambah data ke riwayat dan ini perulangan for untuk menyusun teks riwayat pada Modul 1 ArrayList, Modul 3 Perulangan dan Modul 8 GUI
        riwayat.add(nama + " (" + angka + ") -> " + slip.getKategori(angka));

        String teksRiwayat = "";
        for (int i = 0; i < riwayat.size(); i++) {
            teksRiwayat += (i + 1) + ". " + riwayat.get(i) + "\n";
        }
        areaRiwayat.setText(teksRiwayat);
    }

    // Ini method main untuk memulai menjalankan jendela GUI pada Modul 4 Method main dan Modul 8 GUI Programming
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}