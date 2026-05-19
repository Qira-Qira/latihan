public class Kasir extends Menu {
    private String namaKasir;


    public Kasir (String makanan, double harga, int stok, String namaKasir){
        super(makanan,harga,stok);

        this.namaKasir = namaKasir;
    }

    public double hitung(int jmlhBeli){
        return getHarga() * jmlhBeli;
    }

    public void tampil(){
        super.tampil();
        System.out.println("Total bayar: " + hitung(6));
    }
}
