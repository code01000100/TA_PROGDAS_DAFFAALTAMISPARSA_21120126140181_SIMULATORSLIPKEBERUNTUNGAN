// Ini class SlipKeberuntungan untuk Modul 5 OOP Class dan ini atribut nama untuk Modul 5 OOP Encapsulation
public class SlipKeberuntungan {
    private String nama;

    // Ini array KATEGORI untuk menyimpan daftar status keberuntungan pada Modul 1 Variabel, Tipe Data dan Array
    private final String[] KATEGORI = {
            "KEBERUNTUNGAN BESAR",
            "KEBERUNTUNGAN BAIK",
            "KEBERUNTUNGAN CUKUP",
            "KEBERUNTUNGAN KECIL",
            "KURANG BERUNTUNG",
            "SANGAT KURANG BERUNTUNG"
    };

    // Ini konstruktor untuk mengisi atribut nama saat objek dibuat pada Modul 5 OOP Constructor
    public SlipKeberuntungan(String nama) {
        this.nama = nama;
    }

    // Ini method tentukanIndeks untuk mencocokkan angka ke indeks array pada Modul 2 Pengkondisian if-else dan Modul 4 Method
    public int tentukanIndeks(int angka) {
        if (angka >= 85) {
            return 0;
        } else if (angka >= 65) {
            return 1;
        } else if (angka >= 45) {
            return 2;
        } else if (angka >= 25) {
            return 3;
        } else if (angka >= 10) {
            return 4;
        } else {
            return 5;
        }
    }

    // Ini method buatPesanSlip untuk merangkai teks hasil slip pada Modul 4 Function dan Method
    public String buatPesanSlip(int angka) {
        int idx = tentukanIndeks(angka);
        return "=== SLIP KEBERUNTUNGAN ===\n" +
                "Nama         : " + nama + "\n" +
                "Angka Undian : " + angka + "\n" +
                "Status       : " + KATEGORI[idx];
    }

    // Ini method getKategori untuk mengambil teks kategori saja pada Modul 4 Function dan Method
    public String getKategori(int angka) {
        return KATEGORI[tentukanIndeks(angka)];
    }
}