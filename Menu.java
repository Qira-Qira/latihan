public class Menu {
  private String makanan;  
  private double harga;
  private int stok;

  public Menu(String makanan, double harga, int stok){
    this.makanan = makanan;
    this.harga = harga;
    this.stok = stok;
  }

  public String getMakanan(){
    return makanan;
  }
  public double getHarga(){
    return harga;
  }
  public int getStok(){
    return stok;
  }

  public void tampil(){
    System.out.println("Makanan: " + makanan);
    System.out.println("Harga: " + harga);
    System.out.println("Stok: " + stok);
  }
}
