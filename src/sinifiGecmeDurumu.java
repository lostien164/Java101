import java.util.Scanner;

public class sinifiGecmeDurumu {
    public static void main(String[] args){
        int mat , fizik , turkce , kimya , muzik;

        Scanner input = new Scanner(System.in);

        System.out.print("Matematik notunuzu giriniz : " );
        mat  = input.nextInt();

        if(mat < 0 || mat > 100  ){
            System.out.print("Hata Lütfen 0-100 arasi bir sayi giriniz : ");
            mat = input.nextInt();
        }

        System.out.print("Fizik notunuzu giriniz = ");
        fizik = input.nextInt();
        if(fizik < 0 || fizik > 100){
            System.out.print("Gecerli bir not degeri giriniz = ");
            fizik = input.nextInt();
        }


        System.out.print("Türkce notunuzu giriniz = ");
        turkce = input.nextInt();
        if(turkce < 0 || turkce > 100){
            System.out.print("Gecerli bir not degeri giriniz = ");
            turkce = input.nextInt();
        }

        System.out.print("Kimya notunuzu giriniz = ");
        kimya = input.nextInt();
        if(kimya < 0 || kimya > 100){
            System.out.print("Gecerli bir not degeri giriniz = ");
            kimya = input.nextInt();
        }

        System.out.print("Müzik notunuzu giriniz = ");
        muzik = input.nextInt();
        if(muzik < 0 || muzik > 100){
            System.out.print("Gecerli bir not degeri giriniz = ");
            muzik = input.nextInt();
        }

        double ortalama = (mat + fizik + turkce + kimya + muzik ) / 5;
        System.out.println("Ortalamaniz = " + ortalama);

        if(ortalama > 55 ){
            System.out.println("Tebrikler sinifi gectiniz!");
        }else{
            System.out.println("Maalesef sinifta kaldiniz!");
        }
    }
}
