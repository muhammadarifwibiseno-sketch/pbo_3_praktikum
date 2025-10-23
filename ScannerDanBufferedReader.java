
package Pbo_Tugas_3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Scanner;

public class ScannerDanBufferedReader {
    public static void main(String[] args) throws IOException {
        System.out.println("--- DEMO MENGGUNAKAN SCANNER ---");
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan Nama (Scanner): ");
        String namaScanner = scanner.nextLine();
        
        System.out.print("Masukkan Usia (Scanner): ");
        int usiaScanner = scanner.nextInt(); 
        
        System.out.println("hai my name is  " + namaScanner + " aku " + usiaScanner + " tahun.");
        System.out.println("--------------------------------");
        
        
       
        System.out.println("--- DEMO MENGGUNAKAN BUFFEREDREADER ---");
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.print("Masukkan Nama (BufferedReader): ");
        String namaReader = reader.readLine(); 
        
        System.out.print("Masukkan Usia (BufferedReader): ");
        String usiaString = reader.readLine();
        
        int usiaReader = Integer.parseInt(usiaString); 
        
        System.out.println("hai my name is " + namaReader + " aku " + usiaReader + " tahun.");
        System.out.println("--------------------------------");
        
    }
}

