
package Pbo_Tugas_3;

import java.util.Scanner;
public class Sentripetal {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        double massa;      
        double kecepatan;   
        double jariJari;   
        double gayaSentripetal; 

        System.out.println("==========================================");
        System.out.println("  PROGRAM PENGHITUNG GAYA SENTRIPETAL ");
        System.out.println("==========================================");
        
        System.out.print("Masukkan Massa Benda (m) dalam kg : ");
        massa = input.nextDouble();
        
        System.out.print("Masukkan Kecepatan Linier (v) dalam m/s : ");
        kecepatan = input.nextDouble();
        
        System.out.print("Masukkan Jari-Jari Lintasan (r) dalam m : ");
        jariJari = input.nextDouble();
        
        // --- PROSES PERHITUNGAN ---
        
        // Rumus: Fc = (m * v^2) / r
        
        // Hitung Kecepatan kuadrat (v^2)
        double kecepatanKuadrat = kecepatan * kecepatan; 
        // Hitung Gaya Sentripetal
        gayaSentripetal = (massa * kecepatanKuadrat) / jariJari;
        
        System.out.println("\n==========================================");
        System.out.println("              HASIL PERHITUNGAN           ");
        System.out.println("==========================================");
        
        System.out.println("Massa Benda (m)   : " + massa + " kg");
        System.out.println("Kecepatan (v)     : " + kecepatan + " m/s");
        System.out.println("Jari-Jari (r)     : " + jariJari + " m");
        System.out.println("------------------------------------------");
       
        System.out.println("Gaya Sentripetal (Fc): " + gayaSentripetal + " Newton");
        System.out.println("==========================================");
    }
}


