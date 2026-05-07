class Produk {
    private String idBuku;
    private String jenisBuku;
    private double harga;
    private int stok;

    public Produk(String idBuku, String jenisBuku, double harga, int stok) {
        this.idBuku = idBuku;
        this.jenisBuku = jenisBuku;
        this.harga = harga;
        this.stok = stok;
    }

    public double getHarga() {
        return harga;
    }

    public String getjenisBuku() {
        return jenisBuku;
    }

    public void updateStok(int jumlah) {
        stok -= jumlah;
    }
}