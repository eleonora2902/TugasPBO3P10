
package tugas10;

import java.util.Scanner;

public class BujurSangkar extends Bentuk{
    Scanner input = new Scanner(System.in);
    @Override
    public void Luas() {
        System.out.print("masukan sisi : ");
        int sisi = input.nextInt();
        int hasil = sisi * sisi;
        System.out.println("Luas Bujur sangkar adalah : " + hasil);
    }
    
}
