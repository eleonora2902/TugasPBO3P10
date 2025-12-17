
package tugas10;

import java.util.Scanner;

public class Lingkaran extends Bentuk{
    Scanner input = new Scanner(System.in);

    @Override
    public void Luas() {
        System.out.print("masukan jari : ");
        double jari = input.nextDouble();
        double hasil = 3.14 * (jari * jari);
        System.out.println("Luas Lingkaran adalah : " + hasil);
    }
    
    
}
