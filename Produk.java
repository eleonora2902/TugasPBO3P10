
package tugas10;

public class Produk {
    String judul;
    String penulis;
    private int harga;

    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }
    
    Produk(String judul,String penulis){
        this.judul = judul;
        this.penulis = penulis;
    }
    
    public void tampil(){
        System.out.println("HARGA PRODUK");
    }
}

class komik extends Produk{
    int jumlahHalaman;
    private int harga;

    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }
 
    public komik(String judul, String penulis,int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }
    
    
    public void getinfoproduk(){
        System.out.println("judul komik : " + judul);
        System.out.println("penulis komik : " + penulis);
        System.out.println("jumlah halaman : " + jumlahHalaman);
    }
    
    @Override
    public void tampil() {
        System.out.println("harga komik : " + getHarga());
    }
    
    

}

class game extends Produk{
    int waktu;
    private int harga;

    public int getHarga() {
        return harga;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }
    
    public game(String judul, String penulis,int waktu) {
        super(judul, penulis);
        this.waktu = waktu;
    }
     public void getinfoproduk(){
        System.out.println("judul game : " + judul);
        System.out.println("pembuat game : " + penulis);
        System.out.println("waktu main : " + waktu + " jam ");
    }

    @Override
    public void tampil() {
        System.out.println("Harga game : " + getHarga());
    }
}
