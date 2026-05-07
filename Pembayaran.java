abstract class Pembayaran {
    protected double jumlahBayar;

    public Pembayaran(double jumlahBayar) {
        this.jumlahBayar = jumlahBayar;
    }

    public abstract void prosesPembayaran(double total);

    public double getKembalian(double total) {
        return jumlahBayar - total;
    }
}