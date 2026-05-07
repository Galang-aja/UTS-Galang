class QRIS extends Pembayaran {

    public QRIS(double jumlahBayar) {
        super(jumlahBayar);
    }

    @Override
    public void prosesPembayaran(double total) {
        System.out.println("Pembayaran QRIS berhasil");
        System.out.println("Total dibayar: " + jumlahBayar);
    }
}