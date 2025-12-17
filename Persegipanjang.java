
package tugas10;

import java.util.Scanner;

public class Persegipanjang extends Bentuk{
    Scanner input = new Scanner(System.in);
    
    @Override
    public void Luas() {
        System.out.print("masukan panjang : ");
        int panjang = input.nextInt();
        System.out.print("masukan lebar : ");
        int lebar = input.nextInt();
        int hasil = panjang * lebar;
        System.out.println("Luas Persegi panjang adalah " + hasil);
    }
    
}
