import java.util.ArrayList;

class Transaksi {
    private String idTransaksi;
    private ArrayList<DetailTransaksi> detailList = new ArrayList<>();

    public Transaksi(String idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public void tambahDetail(Produk produk, int jumlah) {
        detailList.add(new DetailTransaksi
}