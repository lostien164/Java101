import java.util.Scanner;

public class bodyMassIndex {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        double boy , BMI;
        int kilo;
        System.out.print("Lütfen boyunuzu girin(örn. = 1,65) = ");
        boy = input.nextDouble();
        System.out.print("Lütfen kilonuzu giriniz = ");
        kilo = input.nextInt();
        BMI = kilo / (boy * boy);
        System.out.println("Your BMI(body mass index) " + BMI);

        if (BMI < 18.5){
            System.out.println("You're underweight!You should try to eat more!");
        } else if (18.5 < BMI && BMI< 24.9) {
            System.out.println("Your weight is normal.Well done!");
        } else if (25 < BMI && BMI < 29.9) {
            System.out.println("You're overweight.With sport and healthy nutrition,you will be better!");
        }else{
            System.out.println("You f*cked up!");
        }
    }
}
