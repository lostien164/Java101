import java.util.Scanner;

public class NotOrtalamasi {
    public static void main(String[] args){
        Scanner not = new Scanner(System.in);

        System.out.println("Matematik dersinin notlarini giriniz!");
        int mnot1 , mnot2 , mnot3;
        System.out.print("1.sinav notu = ");
        mnot1 = not.nextInt();
        System.out.print("2.sinav notu = ");
        mnot2 = not.nextInt();
        System.out.print("3.sinav notu = ");
        mnot3 = not.nextInt();
        double mnotOrtalama = ((mnot1 + mnot2 + mnot3) / 3);
        System.out.println("Matematik notlarinin ortalamasi = " + mnotOrtalama );

        System.out.println("Fizik dersinin notlarini giriniz!");
        int fnot1 , fnot2 , fnot3;
        System.out.print("1.sinav notu = ");
        fnot1 = not.nextInt();
        System.out.print("2.sinav notu = ");
        fnot2 = not.nextInt();
        System.out.print("3.sinav notu = ");
        fnot3 = not.nextInt();
        double fnotOrtalama = (fnot1 + fnot2 + fnot3) / 3;
        System.out.println("Fizik notlarinin ortalamasi = " + fnotOrtalama);

        System.out.println("Kimya dersinin notlarini giriniz!");
        int knot1 , knot2 , knot3;
        System.out.print("1.sinav notu = ");
        knot1 = not.nextInt();
        System.out.print("2.sinav notu = ");
        knot2 = not.nextInt();
        System.out.print("3.sinav notu = ");
        knot3 = not.nextInt();
        double knotOrtalama = (knot1 + knot2 + knot3) / 3;
        System.out.println("Kimya notlarinin ortalamasi = " + knotOrtalama);

        System.out.println("Türkce dersinin notlarini giriniz!");
        int tnot1 , tnot2 , tnot3;
        System.out.print("1.sinav notu = ");
        tnot1 = not.nextInt();
        System.out.print("2.sinav notu = ");
        tnot2 = not.nextInt();
        System.out.print("3.sinav notu = ");
        tnot3 = not.nextInt();
        double tnotOrtalama = (tnot1 + tnot2 + tnot3) / 3;
        System.out.println("Türkce notlarinin ortalamasi = " + tnotOrtalama);

        System.out.println("Tarih dersinin notlarini giriniz!");
        int tanot1 , tanot2 , tanot3;
        System.out.print("1.sinav notu = ");
        tanot1 = not.nextInt();
        System.out.print("2.sinav notu = ");
        tanot2 = not.nextInt();
        System.out.print("3.sinav notu = ");
        tanot3 = not.nextInt();
        double tanotOrtalama = (tanot1 + tanot2 + tanot3) / 3;
        System.out.println("Tarih notlarinin ortalamasi = " + tanotOrtalama);

        System.out.println("Müzik dersinin notlarini giriniz!");
        int munot1 , munot2 , munot3;
        System.out.print("1.sinav notu = ");
        munot1 = not.nextInt();
        System.out.print("2.sinav notu = ");
        munot2 = not.nextInt();
        System.out.print("3.sinav notu = ");
        munot3 = not.nextInt();
        double munotOrtalama = (munot1 + munot2 + munot3) / 3;
        System.out.println("Müzik notlarinin ortalamasi = " + munotOrtalama);

        double ortalama = (mnotOrtalama + fnotOrtalama + knotOrtalama + tnotOrtalama + tanotOrtalama + munotOrtalama) / 6;
        System.out.println(((ortalama > 60) ? "Sinifi gectiniz.Tebrikler! " : "Sinifta kaldiniz.Kalkin ders calisin!"));
    }
}
