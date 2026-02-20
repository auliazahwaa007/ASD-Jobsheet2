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
    }
}
