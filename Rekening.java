class Rekening {
    protected String nomorRekening;
    protected double saldo;

    public Rekening(String nomorRekening, double saldo) {
        this.nomorRekening = nomorRekening;
        this.saldo = saldo;
    }

    public void tampilInfo() {
        System.out.println("No Rekening: " + nomorRekening);
        System.out.println("Saldo: " + saldo);
    }
}
