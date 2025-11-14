import java.util.Scanner;

public class areaAndCircumferenceofCircle {
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        double pi = 3.14, area , circumference;
        int r , angle;

        System.out.print("Dairenin yaricapini giriniz = ");
        r = input.nextInt();
        System.out.println("Merkez aciyi giriniz = ");
        angle = input.nextInt();

        area = (pi * r * r * angle) / 360;
        circumference = 2 * pi * r;
        System.out.println("Area of the Circle = " + area);
        System.out.println("Circumference of the Circle = " + circumference);
    }
}
