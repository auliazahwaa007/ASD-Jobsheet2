public class DosenMain07 {
    public static void main(String[] args) {

        Dosen07 dsn1 = new Dosen07();
        dsn1.idDosen = "DS001";
        dsn1.nama = "Dr. Andi Pratama";
        dsn1.statusAktif = true;
        dsn1.tahunBergabung = 2015;
        dsn1.bidangKeahlian = "Algoritma";

        dsn1.tampilInformasi();
        System.out.println("Masa Kerja: " + dsn1.hitungMasaKerja(2025) + " tahun");

        dsn1.setStatusAktif(false);
        dsn1.ubahKeahlian("Kecerdasan Buatan");
        dsn1.tampilInformasi();

        Dosen07 dsn2 = new Dosen07("DS002", "Prof. Budi Santoso", true, 2010, "Basis Data");

         dsn2.tampilInformasi();
        System.out.println("Masa Kerja: " + dsn2.hitungMasaKerja(2025) + " tahun");

        dsn2.setStatusAktif(true);
        dsn2.ubahKeahlian("Data Science");
        dsn2.tampilInformasi();
    }
}
