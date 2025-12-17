
package tugas10;

public class KapalLaut extends Kendaraan{
    String nama;
    String jenis;
    
    KapalLaut(String nama,String jenis){
        this.nama = nama;
        this.jenis = jenis;
    }

    @Override
    void informasi() {
        System.out.println("Nama KapalLawud : " + nama);
        System.out.println("Jenis KapalLawud : " + jenis);
    }
    
    
}
