public class Main {
    public static void main(String[] args) {

        Produk p1 = new Produk("P01", "BukuDongeng", 15000, 10);
        Produk p2 = new Produk("P02", "BukuMotivasi", 75000, 5);

       Kasir kasir = new Kasir("K01", "Galang");
        Transaksi t = kasir.buatTransaksi("T01");
        t.tambahDetail(p1, 2);
        t.tambahDetail(p2, 1);

        Pembayaran bayar = new QRIS(90000);

        t.prosesPembayaran(bayar);
        
    }
}
// Nama : Gede Galang Rispawan
// NIM  : 2515101051