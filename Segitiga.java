
package tugas10;

import java.util.Scanner;

public class Segitiga extends Bentuk{
    Scanner input = new Scanner(System.in);

    @Override
    public void Luas() {
        System.out.print("masukan alas : ");
        double alas = input.nextDouble();
        System.out.print("masukan tinggi : ");
        double tinggi = input.nextDouble();
        double hasil = 0.5 * alas * tinggi;
        System.out.println("Luas Segitiga  adalah : " + hasil);
    }
    
    
}
