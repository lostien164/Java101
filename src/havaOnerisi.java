import java.util.Scanner;

public class havaOnerisi {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Sicakliga göre etkinlik önerme programina hosgeldiniz!");
        int heat;
        System.out.print("Sicaklik derecesini giriniz = ");
        heat = input.nextInt();

        if(heat < 5){
            System.out.println("Hava cok soguk.Kayak yapmak icin güzel bir vakit!");
        }else if(5 < heat && heat < 15){
            System.out.println("Arkadasiniz veya bir sevdiginizle sinemaya gitmek icin güzel bir hava!");
        }else if(15 < heat && heat < 25){
            System.out.println("Hava güzel,günes parliyor ve kuslar civildiyor.Piknik yapmak icin güzel bir hava!");
        }else{
            System.out.println("Bu sicakta yapilacak en iyi seylerden biri kendinizi sulara birakmak ve yüzmektir!");
        }


    }
}
