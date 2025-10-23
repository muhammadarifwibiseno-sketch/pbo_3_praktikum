
package Pbo_Tugas_3;

import java.util.Scanner;

public class Hitung_Belanja{

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
       
        String nama = "";
        double totalBelanja = 0;
        double diskonPersen = 0;
        double diskonNominal = 0;
        double totalBayar = 0;
        double bayarCustomer = 0; 
        double kembalian = 0;

        
        System.out.print("Masukkan Nama Pelanggan : ");
        nama = input.nextLine();
        
        System.out.print("Masukkan Total Belanja (Rp) : ");
        totalBelanja = input.nextDouble(); 
        
        System.out.print("Masukkan Diskon (%) : ");
        diskonPersen = input.nextDouble(); 
        
        System.out.print("Masukkan Uang yang Dibayarkan (Rp) : ");
        bayarCustomer = input.nextDouble(); 
        
      
        
        diskonNominal = totalBelanja * (diskonPersen / 100);
        totalBayar = totalBelanja - diskonNominal;
        kembalian = bayarCustomer - totalBayar;
        
       
        
        System.out.println("\n====================================");
        System.out.println("         STRUK PEMBAYARAN           ");
        System.out.println("====================================");
        
        System.out.println("Nama                       : " + nama);
        System.out.println("Total Belanja Awal (Rp)    : " + totalBelanja);
        System.out.println("Diskon (" + diskonPersen + "%) : Rp " + diskonNominal);
        
       
        System.out.println("Total (Yang harus dibayar) : " + totalBayar);
        
        System.out.println("------------------------------------");
        
       
        System.out.println("Bayar (Uang Customer)      : " + bayarCustomer);
        
        
        System.out.println("Kembalian (Rp)             : " + kembalian);
        
        System.out.println("====================================\n");

      
    }
}


