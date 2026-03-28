class RekeningValas extends Rekening implements TransferGlobal {

    public RekeningValas(String nomorRekening, double saldo) {
        super(nomorRekening, saldo);
    }

    @Override
    public void prosesTransaksi(double jumlah) {
        if (ProtokolKeamanan.validasiTransaksi()) {
            saldo -= jumlah;
            System.out.println("Transaksi berhasil: -" + jumlah);
        }
    }

    @Override
    public void autentikasiDigital() {
        System.out.println("Autentikasi digital berhasil.");
    }

    @Override
    public void konversiMataUang(String mataUangTujuan) {
        System.out.println("Konversi ke: " + mataUangTujuan);
    }

    @Override
    public void kirimInternasional(String negaraTujuan) {
        System.out.println("Transfer ke: " + negaraTujuan);
    }
}