import java.util.Scanner;

public class kdvHesaplama {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        double tutar , kdvOrani = 0.18;
        System.out.print("Tutar giriniz = ");
        tutar = input.nextDouble();

        double kdvTutari = kdvOrani * tutar;
        double kdvliTutari = kdvTutari + tutar;
        System.out.println("KDV' li tutar = " + kdvliTutari);
    }
}
