
package tugas10;

public class Pesawat extends Kendaraan{
    String nama;
    String jenis;
    
    Pesawat(String nama,String jenis){
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    void informasi() {
        System.out.println("nama pesawat : " + nama);
        System.out.println("jenis pesawat : " + jenis);
    }
    
    
}
