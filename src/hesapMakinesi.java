import java.util.Scanner;

public class hesapMakinesi {
    public static void main(String[] args){
        int n1 , n2 , secim;

        Scanner input = new Scanner(System.in);
        System.out.print("1.deger = ");
        n1 = input.nextInt();
        System.out.print("2.deger = ");
        n2 = input.nextInt();

        System.out.println("1-Toplama\n2-Cikarma\n3-Carpma\n4-Bölme\n5-Kalan Bulma");
        System.out.print("Seciminiz(islem numarasini giriniz) = ");
        secim = input.nextInt();

        switch (secim){
            case 1:
                System.out.print("Degerlerin Toplami = " + (n1 + n2));
                break;
            case 2:
                System.out.print("Degerlerin Cikarimi = " + (n1 - n2));
                break;
            case 3:
                System.out.print("Degerlerin Carpimi = " + (n1 * n2));
                break;
            case 4:
                System.out.print("Degerlerin Bölümü = " + (n1 / n2));
                break;
            case 5:
                System.out.println("Degerlerin Kalani = " + (n1 % n2));
                break;
            default:
                System.out.println("Lütfen gecerli bir deger giriniz!");
        }
    }
}
