public class MahasiswaMain07 {
    public static void main(String[] args) {
        Mahasiswa07 mhs1 = new Mahasiswa07();
        mhs1.nama = "Fara Fitria Novanza";
        mhs1.nim = "254107060020";
        mhs1.kelas = "SIB 1D";
        mhs1.ipk = 3.55;

        mhs1.tampilkanInformasi();
        mhs1.ubahKelas("SIB 2D");
        mhs1.updateIpk(4.00);
        mhs1.tampilkanInformasi();

        Mahasiswa07 mhs2 = new Mahasiswa07("Akmalia Rima Hati", "254107060039", 3.55, "SIB 2D");
        mhs2.updateIpk(4.00);
        mhs2.tampilkanInformasi();

        Mahasiswa07 mhsNindya = new Mahasiswa07(
        "Nindya Aulia Sari Hardiyanto",
        "254107060033",
        3.55,
        "SIB 1D");
        mhsNindya.tampilkanInformasi();
    }
}
