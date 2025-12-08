import java.util.Scanner;

public class burcProgrami {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int dogumGunu;
        String dogumAyi;

        System.out.print("Dogum ayinizi girin = ");
        dogumAyi = input.nextLine();
        System.out.print("Dogum gününüzü giriniz(sayi olarak) = ");
        dogumGunu = input.nextInt();

        if(dogumAyi.equals("mart")){
            if(21 <= dogumGunu  && dogumGunu <= 31){
                System.out.println("Koc burcusunuz.");
            }else if(dogumAyi.equals("mart")){
                if(1 <= dogumGunu && dogumGunu <= 20){
                    System.out.println("Balik burcusunuz.");
                }
        }else if(dogumAyi.equals("nisan")) {
            if (1 <= dogumGunu && dogumGunu <= 20) {
                System.out.println("Koc burcusunuz.");
            }
        }else if(dogumAyi.equals("nisan")){
            if(21 <= dogumGunu && dogumGunu <= 30){
                System.out.println("Boga burcusunuz.");
            }
        }else if(dogumAyi.equals("mayis")){
            if(1 <= dogumGunu && dogumGunu <= 21){
                System.out.println("Koc burcusunuz.");
            }
        }else if(dogumAyi.equals("mayis")){
            if(22 <= dogumGunu && dogumGunu <= 31){
                System.out.println("Ikizler burcusunuz.");
            }
        }else if(dogumAyi.equals("haziran")){
            if(1 <= dogumGunu && dogumGunu <= 22){
                System.out.println("Ikizler burcusunuz.");
            }
        }else if(dogumAyi.equals("haziran")){
            if(23 <= dogumGunu && dogumGunu <= 30){
                System.out.println("Yengec burcusunuz.");
            }
        }else if(dogumAyi.equals("temmuz")){
            if(1 <= dogumGunu && dogumGunu <= 22){
                System.out.println("Yengec burcusunuz.");
            }
        }else if(dogumAyi.equals("temmuz")){
            if(23 <= dogumGunu && dogumGunu <= 31){
                System.out.println("Aslan burcusunuz.");
            }
        }else if(dogumAyi.equals("agustos")){
            if(1 <= dogumGunu && dogumGunu <= 22){
                System.out.println("Aslan burcusunuz.");
            }
        }else if(dogumAyi.equals("agustos")){
            if(23 <= dogumGunu && dogumGunu <= 31){
                System.out.println("Basak burcusunuz.");
            }
        }else if(dogumAyi.equals("eylul")){
            if(1 <= dogumGunu && dogumGunu <= 22){
                System.out.println("Basak burcusunuz.");
            }
        } else if (dogumAyi.equals("eylul")){
            if(23 <= dogumGunu && dogumGunu <= 30){
                System.out.println("Terazi burcusunuz.");
            }
        } else if (dogumAyi.equals("ekim")) {
            if(1 <= dogumGunu && dogumGunu <= 22){
                System.out.println("Terazi burcusunuz.");
            }
        }else if(dogumAyi.equals("ekim")){
            if(23 <= dogumGunu && dogumGunu <= 31){
                System.out.println("Akrep burcusunuz.");
            }
        }else if(dogumAyi.equals("kasim")){
            if(1 <= dogumGunu && dogumGunu <= 21){
                System.out.println("Akrep burcusunuz.");
            }
        }else if(dogumAyi.equals("kasim")){
            if(22 <= dogumGunu && dogumGunu <= 30){
                System.out.println("Yay burcusunuz.");
            }
        }else if(dogumAyi.equals("aralik")){
            if(1 <= dogumGunu && dogumGunu <= 21){
                System.out.println("Yay burcusunuz.");
            }
        } else if (dogumAyi.equals("aralik")) {
            if(22 <= dogumGunu && dogumGunu <= 31){
                System.out.println("Oglak burcusunuz.");
            }
        }else if(dogumAyi.equals("ocak")){
            if(1 <= dogumGunu && dogumGunu <= 21){
                System.out.println("Oglak burcusunuz.");
            }
        }else if(dogumAyi.equals("ocak")){
            if(22 <= dogumGunu && dogumGunu <= 31){
                System.out.println("Kova burcusunuz.");
            }
        }else if(dogumAyi.equals("subat")){
            if(1 <= dogumGunu && dogumGunu <= 19){
                System.out.println("Kova burcusunuz.");
            }
        } else if (dogumAyi.equals("subat")) {
            if(20 <= dogumGunu && dogumGunu <= 20){
                System.out.println("Balik burcusunuz.");
            }
        }
        }else{
            System.out.println("Lütfen aylari girerken türkce karakter kullanmayin veya aylarin kac gün olduguna dikkat edin");
        }
    }
    }

