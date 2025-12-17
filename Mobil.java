
package tugas10;

public class Mobil extends Kendaraan{
    String nama;
    String jenis;
    
    Mobil(String nama,String jenis){
        this.nama = nama;
        this.jenis = jenis;
    }
    
    @Override
    void informasi() {
        System.out.println("nama mobil : " + nama);
        System.out.println("jenis mobil : " + jenis);
    }
    
    
}
