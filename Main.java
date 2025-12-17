
package tugas10;

public class Main {
    public static void main(String[] args) {
        Bentuk b = new Bentuk();
        Bentuk b1 = new Persegipanjang();
        Bentuk b2 = new BujurSangkar();
        Bentuk b3 = new Segitiga();
        Bentuk b4 = new Lingkaran();
        Universitas Univ = new Universitas();
        Kendaraan K = new Kendaraan();
        Mobil m = new Mobil("Mercedess","SUV");
        Pesawat p = new Pesawat("Lion Air","JET");
        KapalLaut kl = new KapalLaut("BMW","selam");
        
        K.informasi();
        m.informasi();
        p.informasi();
        kl.informasi();
        
//        b1.Luas();
//        b2.Luas();
//        b3.Luas();
//        b4.Luas();

//          Univ.nama = "UNIVERSITAS SURYAKANCANA";
//          Univ.alamat = "pasir gede raya";
//          Univ.telepon = 81233210;
//          Univ.provinsi = "Jawa Barat";
//          Univ.negara = "INDONESIA";
//          Univ.InformasiUniv();

//        Produk p = new Produk("Ep ep", "Sugeng");
//        p.setHarga(30000);
//        komik k = new komik("10 dosa besar soekarno","tan malaka",300);
//        k.getinfoproduk();
//        k.setHarga(40000);
//        k.tampil();
//        game g = new game("Little Nightmares II","tersier Studio",20);
//        g.getinfoproduk();
//        g.setHarga(400000);
//        g.tampil();
        
          
         
       
    }
}
