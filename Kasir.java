class Kasir {
    private String idKasir;
    private String nama;

    public Kasir(String idKasir, String nama) {
        this.idKasir = idKasir;
        this.nama = nama;
    }

    public Transaksi buatTransaksi(String idTransaksi) {
        return new Transaksi(idTransaksi);
    }
}