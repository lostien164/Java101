import java.util.Scanner;

//taksimetre acilis ücreti 10tl'dir.

public class taksimetreProgrami {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        double perKM = 2.20, km , total = 10;
        System.out.print("Kac km'lik yol gidilicek = ");
        km = input.nextDouble();
        total += (perKM * km);
        System.out.println((total < 20 ) ? 20 : total);
    }
}
