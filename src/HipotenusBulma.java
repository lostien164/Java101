import java.util.Scanner;

public class HipotenusBulma {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int kenar1, kenar2 ;
        System.out.print("1.kenar uzunlugu = ");
        kenar1 = input.nextInt();
        System.out.print("2.kenar uzunlugu = ");
        kenar2 = input.nextInt();

        int kenarlar = (kenar1 * kenar1) + (kenar2 * kenar2);
        double hipotenus = Math.sqrt(kenarlar);
        System.out.println("Hiptenüs uzunlugu = " + hipotenus);

        int alan = (kenar1 * kenar2 ) / 2;
        System.out.println("Ücgenin alani = " + alan);
    }
}
