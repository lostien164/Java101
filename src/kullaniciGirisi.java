import java.util.Scanner;

public class kullaniciGirisi {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        String userName , password;
        String newPassword;

        System.out.print("Kullanici adiniz = ");
        userName = input.nextLine();
        System.out.print("Sifreniz = ");
        password = input.nextLine();

        if(userName.equals("hunaf") && password.equals("hunaf123")){
            System.out.println("Giris basarili!");
        }else if(!(password.equals("hunaf123"))){
            int choice;
            System.out.println("Sifrenizi sifirlamak ister misiniz ?");
            System.out.println("1-Evet\n2-Hayir");
            System.out.print("Seciminiz = ");
            choice = input.nextInt();

            input.nextLine();  //int degerden sonra String bir deger alinca hata olusmasini engellemek icin.

            if(choice == 1){

                System.out.println("Yeni sifrenizi girin = ");
                newPassword = input.nextLine();
                System.out.println("Sifreniz basariyla güncellendi.");
            }else{
                System.out.println("Lütfen tekrar deneyiniz!");
            }
    }
}}
