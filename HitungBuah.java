
package Pbo_Tugas_3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class HitungBuah { 
    public static void main(String[] args) throws IOException, NumberFormatException {
        
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        
        int manggaDibeli = 0;
        int jambuPerTetangga = 0;
        int jumlahTetangga = 0;
        int manggaBusuk = 0;

        int totalJambuDibeli;
        int totalSemuaBuahDibeli;
        int totalBuahDiterima;

        System.out.println("==========================================");
        System.out.println(" PROGRAM PENGHITUNG TOTAL BUAH IBU SISCA  ");
        System.out.println("==========================================");
        
        System.out.print("Masukkan Mangga yang dibeli (pcs): ");
        manggaDibeli = Integer.parseInt(reader.readLine());
        
        System.out.print("Masukkan Jambu per tetangga (pcs): ");
        jambuPerTetangga = Integer.parseInt(reader.readLine());
        
        System.out.print("Masukkan Jumlah Tetangga: ");
        jumlahTetangga = Integer.parseInt(reader.readLine());
        
        System.out.print("Masukkan Mangga yang Busuk (pcs): ");
        manggaBusuk = Integer.parseInt(reader.readLine());
           
        totalJambuDibeli = jambuPerTetangga * jumlahTetangga;
        totalSemuaBuahDibeli = manggaDibeli + totalJambuDibeli;
        totalBuahDiterima = totalSemuaBuahDibeli - manggaBusuk;
        
        System.out.println("\n==========================================");
        System.out.println("              RINCIAN HASIL               ");
        System.out.println("==========================================");
        System.out.println("Mangga Awal Dibeli : " + manggaDibeli + " pcs");
        System.out.println("Jambu Dibeli       : " + totalJambuDibeli + " pcs (" + jumlahTetangga + " x " + jambuPerTetangga + ")");
        System.out.println("Mangga Busuk       : " + manggaBusuk + " pcs");
        System.out.println("------------------------------------------");
        
        System.out.println("TOTAL BUAH YANG DIBELI (awal) : " + totalSemuaBuahDibeli + " pcs");
        System.out.println("TOTAL BUAH YANG DITERIMA/BAIK : " + totalBuahDiterima + " pcs");
        System.out.println("==========================================");
        
    }
}


