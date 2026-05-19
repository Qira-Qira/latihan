public class Main {
    public static void main (String args[]){
        Menu m = new Menu("Bakso",5000,20);
        Kasir k = new Kasir("doni", "nasgor", 10000, 10);

        System.out.println(m.getMakanan());
        System.out.println(m.getHarga());
        System.out.println(m.getStok());
        
    }
}
