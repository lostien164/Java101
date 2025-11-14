import java.util.Scanner;

public class pricesForVegiFruit {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        //This prices are per a kilo
        double pear = 2.14 ,
                apple = 3.67 ,
                tomate = 1.11 ,
                banane = 0.95 ,
                aubergine = 5.00 ,
                totalPrice
        ;
        double pearKilo ,
                appleKilo ,
                tomateKilo ,
                bananeKilo ,
                aubergineKilo;

        System.out.print("How much kilogramm pear = ");
        pearKilo = input.nextDouble();
        System.out.print("How much kilogramm apple = ");
        appleKilo = input.nextDouble();
        System.out.print("How much kilogramm tomate = ");
        tomateKilo = input.nextDouble();
        System.out.print("How much kilogramm banane = ");
        bananeKilo = input.nextDouble();
        System.out.print("How much kilogramm aubergine = ");
        aubergineKilo = input.nextDouble();

        totalPrice = (pear * pearKilo) +
                (apple * appleKilo) +
                (tomate * tomateKilo) +
                (banane * bananeKilo) +
                (aubergine * aubergineKilo);

        System.out.println("Total price = " + totalPrice);
    }
}
