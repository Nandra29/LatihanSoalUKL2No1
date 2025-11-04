import java.util.Scanner;

public class LatihanSoalUKL2Part1 {
    static int hitungFaktorial(int n) {
        int hasil = 1;                 
        for (int i = 1; i <= n; i++) { 
            hasil *= i;               
        }
        return hasil;                
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat positif: ");
        int angka = input.nextInt();             

        int faktorial = hitungFaktorial(angka);   
        System.out.println("Faktorial dari " + angka + " adalah: " + faktorial);
    }
}
