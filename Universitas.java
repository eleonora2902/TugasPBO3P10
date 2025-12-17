
package tugas10;

public class Universitas implements Universitasinfo{
    String nama;
    String alamat;
    int telepon;
    String provinsi;
    String negara;
    
    
    @Override
    public void InformasiUniv() {
        System.out.println("------INFROMASI UNIVERSITAS-------");
        System.out.println("Nama Universitas : " + nama);
        System.out.println("Alamat : " + alamat);
        System.out.println("Telepon : " + telepon);
        System.out.println("Provinsi : " + provinsi);
        System.out.println("Negara : " + negara);
    }
    
}
