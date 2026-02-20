public class MataKuliah07 {
    String kodeMK;
    String nama;
    int  sks;
    int jmlJam;

    public MataKuliah07() {
    }

    public MataKuliah07(String kodeMK, String nama, int  sks, int jmlJam) {
        this.kodeMK = kodeMK;
        this.nama = nama;
        this.sks = sks;
        this.jmlJam = jmlJam;
    }

    void tampilInformasi() {
        System.out.println("Kode MK: " + kodeMK);
        System.out.println("Nama MK: " + nama);
        System.out.println("SKS: " + sks);
        System.out.println("Jumlah Jam: " + jmlJam);
    }

    void ubahSKS(int sksBaru) {
        sks = sksBaru;
    }

    void tambahJam(int jam) {
        jmlJam += jam;
    }

    void kurangiJam(int jam) {
        jmlJam -= jam;
    }
}
