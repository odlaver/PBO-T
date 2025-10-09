package tugaspbo;

public class Pbot {
    public static void main(String[] args) {
        // set objek via no-argument constructor
        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.setNama("Revaldo");
        mhs1.setNpm("2417052021");
        mhs1.setNilai(80, 88);  // set dua nilai dulu
        mhs1.setNilaiUas(85);   // set uas belakangan
        Mahasiswa.Prodi.tampil(mhs1, "Sistem Informasi");
        
        // set objek via no-argument constructor
        Mahasiswa mhs2 = new Mahasiswa();
        mhs2.setNama("Aldo");
        mhs2.setNpm("2417052022");
        mhs2.setNilai(80, 84, 95);  // set tiga sekaligus
        Mahasiswa.Prodi.tampil(mhs2, "Sistem Informasi");

        // set objek via parameterized constructor
        Mahasiswa mhs3 = new Mahasiswa("Dodo", "2417052023", 75, 82, 88);
        Mahasiswa.Prodi.tampil(mhs3, "Sistem Informasi");

        // tes bobot kustom (overloading kedua)
        double totalKustom = mhs3.hitungNilaiTotal(0.25, 0.35, 0.40);
        System.out.println("Nilai Total Bobot Kustom: " + totalKustom);
    }
}


//class Mahasiswa (class utama)
class Mahasiswa {

    // atribut
    private String nama;
    private String npm;
    private double nilaiTugas;
    private double nilaiUts;
    private double nilaiUas;

    // constructor tanpa arguments
    public Mahasiswa() {
        this.nama = "Tidak ada nama.";
        this.npm = "Null";
        this.nilaiTugas = 0.0;
        this.nilaiUts = 0.0;
        this.nilaiUas = 0.0;
    }

    // parameterized constructor 
    public Mahasiswa(String nama, String npm, double nilaiTugas, double nilaiUts, double nilaiUas) {
        this.nama = nama;
        this.npm = npm;
        this.nilaiTugas = nilaiTugas;
        this.nilaiUts = nilaiUts;
        this.nilaiUas = nilaiUas;
    }

    // setter dan getter
    public String getNama() { 
        return nama; 
    }
    public void setNama(String nama) { 
        this.nama = nama; 
    }

    public String getNpm() { 
        return npm; 
    }
    public void setNpm(String npm) { 
        this.npm = npm; 
    }

    public double getNilaiTugas() { 
        return nilaiTugas; 
    }
    public void setNilaiTugas(double nilaiTugas) { 
        this.nilaiTugas = nilaiTugas; 
    }

    public double getNilaiUts() { 
        return nilaiUts; 
    }
    public void setNilaiUts(double nilaiUts) { 
        this.nilaiUts = nilaiUts; 
    }

    public double getNilaiUas() { 
        return nilaiUas; 
    }
    public void setNilaiUas(double nilaiUas) { 
        this.nilaiUas = nilaiUas; 
    }

    // method overloading untuk set nilai
    // overload 1 (set tiga komponen nilai sekaligus)
    public void setNilai(double tugas, double uts, double uas) {
        this.nilaiTugas = tugas;
        this.nilaiUts = uts;
        this.nilaiUas = uas;
    }

    // overload 1 (set dua komponen)
    public void setNilai(double tugas, double uts) {
        this.nilaiTugas = tugas;
        this.nilaiUts = uts;
        // nilaiUas dibiarin seperti sebelumnya
    }

    // method overloading untuk htiung nilai
    // overload 1: hitung nilai total dengan bobot default (tugas 30%, uts 30%, uas 40%).
    public double hitungNilaiTotal() {
        return (nilaiTugas * 0.30) + (nilaiUts * 0.30) + (nilaiUas * 0.40);
    }


    // overload 2: hitung nilai total dengan bobot kustom.
    public double hitungNilaiTotal(double bobotTugas, double bobotUts, double bobotUas) {
        return (nilaiTugas * bobotTugas) + (nilaiUts * bobotUts) + (nilaiUas * bobotUas);
    }

    // method untuk menampilkan data
    public void tampil() {
        System.out.println("=================================");
        System.out.println("Nama\t\t: " + nama);
        System.out.println("NPM\t\t: " + npm);
        System.out.println("Nilai Tugas\t: " + nilaiTugas);
        System.out.println("Nilai UTS\t: " + nilaiUts);
        System.out.println("Nilai UAS\t: " + nilaiUas);
        System.out.println("Nilai Total\t: " + hitungNilaiTotal());
        System.out.println("=================================");
    }

    // inner class static
    static class Prodi {
        public static void tampil(Mahasiswa mhs, String namaProdi) {
            System.out.println("== " + namaProdi + " ==");
            mhs.tampil();
        }
    }
}

