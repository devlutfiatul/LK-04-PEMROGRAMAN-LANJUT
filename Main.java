public class Main {
    public static void main(String[] args) {

        RekeningValas r = new RekeningValas("123456789", 1000000);

        r.tampilInfo();
        r.autentikasiDigital();
        r.konversiMataUang("USD");
        r.kirimInternasional("Jepang");
        r.prosesTransaksi(250000);

        r.tampilInfo();
    }
}