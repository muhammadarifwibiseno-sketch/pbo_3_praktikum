
package Pbo_Tugas_3;

import java.util.Scanner;
public class HitungWaktuCetak {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
       
        long jumlahNovel;       
        long lembarPerNovel;     
        
        long totalLembar;      
        long totalDetik;         
        
        long hari;
        long jam;
        long menit;
        long detik;

        System.out.println("=============================================");
        System.out.println("  PROGRAM HITUNG WAKTU CETAK NOVEL LENGKAP ");
        System.out.println("      Kecepatan Mesin: 1 lembar/detik ");
        System.out.println("=============================================");
        
        System.out.print("Masukkan Banyaknya Novel yang akan dicetak: ");
        jumlahNovel = input.nextLong(); 
        
        System.out.print("Masukkan Tebalnya Lembar per Novel: ");
        lembarPerNovel = input.nextLong(); 
       
        totalLembar = jumlahNovel * lembarPerNovel;
        
        totalDetik = totalLembar;
        
        final int DETIK_PER_HARI = 86400; // 24 * 60 * 60
        final int DETIK_PER_JAM = 3600;   // 60 * 60
        final int DETIK_PER_MENIT = 60;   // 60
        
        hari = totalDetik / DETIK_PER_HARI;
       
        long sisaDetikSetelahHari = totalDetik % DETIK_PER_HARI;
       
        jam = sisaDetikSetelahHari / DETIK_PER_JAM;
        
        long sisaDetikSetelahJam = sisaDetikSetelahHari % DETIK_PER_JAM;
        
        menit = sisaDetikSetelahJam / DETIK_PER_MENIT;
        
        detik = sisaDetikSetelahJam % DETIK_PER_MENIT;
         
        System.out.println("\n=============================================");
        System.out.println("           WAKTU YANG DIPERLUKAN             ");
        System.out.println("=============================================");
        
        System.out.println("Banyaknya Novel        : " + jumlahNovel);
        System.out.println("Lembar per Novel       : " + lembarPerNovel + " lembar");
        System.out.println("---------------------------------------------");
        System.out.println("TOTAL LEMBAR CETAK     : " + totalLembar + " lembar");
        System.out.println("TOTAL WAKTU CETAK      : " + totalDetik + " detik");
        System.out.println("---------------------------------------------");
        
        System.out.println("Waktu Cetak yang Dibutuhkan:");
        System.out.println("  Hari   : " + hari);
        System.out.println("  Jam    : " + jam);
        System.out.println("  Menit  : " + menit);
        System.out.println("  Detik  : " + detik);
       
    }
}


