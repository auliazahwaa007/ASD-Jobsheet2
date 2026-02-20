public class MataKuliahMain07 {
    public static void main(String[] args) {
     
        MataKuliah07 mk1 = new MataKuliah07();
        mk1.kodeMK = "MK001";
        mk1.nama = "Algoritma dan Struktur Data";
        mk1.sks = 3;
        mk1.jmlJam = 6;

        mk1.tampilInformasi();
        mk1.ubahSKS(4);
        mk1.tambahJam(2);
        mk1.kurangiJam(1);
        mk1.tampilInformasi();

        MataKuliah07 mk2 = new MataKuliah07("MK002", "Basis Data", 3, 6);
        mk2.tampilInformasi();
        mk2.ubahSKS(2);
        mk2.tambahJam(1);
        mk2.kurangiJam(1);
        mk2.tampilInformasi();
    }
}
