import java.util.Scanner;

public class Variables {
    public static void main(String[] args){

        byte vByte = 127;
        short vShort = -1234;
        int vInt = 234563;
        long vLong = 1234567890;
        System.out.println("byte-variable = " + vByte);
        System.out.println("short-variable = "+ vShort);
        System.out.println("integer-variable = " + vInt);
        System.out.println("long-variable = " + vLong);

        float vFloat = 23;
        float vFloat2 = 13.32F;
        double vDouble = 23535646;
        double vDouble2 = -0.23456547;
        System.out.println("float-variable = " + vFloat);
        System.out.println("float-variable = " + vFloat2);
        System.out.println("double-variable = " + vDouble);
        System.out.println("double-variable = " + vDouble2);

        boolean richtig = true;
        boolean falsch = false;
        System.out.println(richtig);
        System.out.println(falsch);

        char c0 = 230;
        char c1 = 'J';
        char c2 = 'A';
        char c3 = 'V';
        char c4 = 'A';
        System.out.println("" + c1 + c2 + c3 + c4);   //if you don't use "" , it is going to sum the variables.
        System.out.println(c0);

        String vStr = "This is a String-Variable.";
        System.out.println(vStr);

        // 1 - Arithmetic Operators
        // + , - , * , / , %
        int a = 1, b = 2, c = 3 , d = 5;
        System.out.println((a + b) * (d / c));
        System.out.println((c * b) % a);

        // 2 - Unary Operators
        // -- , ++
        int a1 = 23 , b1 = 54;
        b1 = b1++;  // postincrement
        a1 = ++b1;  // preincrement
        System.out.println(b1);
        System.out.println(a1);

        int e;
        int e1 = 53 , d1 = 95;
        e = e1--;  //postdecrement
        int e2 = --d1;  //predecrement
        System.out.println(e);
        System.out.println(e2);


        // 3 - Assignment Operators
        // += . -= , *= , /= , %=
        int ass1 = 54 , ass2 = 4 , ass3 = 86 , ass4 = 17 , ass5 = 50;
        System.out.println(ass1 += 1); // ass1 = ass1 + 1;
        System.out.println(ass2 -= 4); // ass2 = ass2 - 4;
        System.out.println(ass3 *= 7); // ass3 = ass3 * 7;
        System.out.println(ass4 /= 17); // ass4 = ass4 / 17;
        System.out.println(ass5 %= 5);  // ass5 = ass5 % 5;


        // 4 - Relational Operators
        // < , > , <= , >= , == , !=
        int rel1 = 2 , rel2 = 4 , rel3 = 0 , rel4 = 34 , rel5 = 95 , rel6 = 101;
        System.out.println(rel1 < rel2);
        System.out.println(rel2 > rel3);
        System.out.println(rel4 <= rel2);
        System.out.println(rel5 >= rel6);
        System.out.println(rel4 == rel2);
        System.out.println(rel5 != rel3);

        // 5 - Logical Operators
        // && , || , !()
        boolean log1 = true;
        boolean log2 = false;
        System.out.println(log1 && log2);
        System.out.println(log1 || log2);
        System.out.println(!(log1));
        System.out.println(!(log1 && log2));


        // 6 - Ternary Operator
        int ter = 2 , ter1 = 34 , ter2 = 54;
        System.out.println(((ter + ter1 + ter2) > 23)  ? "higher than 23" : "lower than 23");


        //user-input
        Scanner input = new Scanner(System.in);
        int a6;
        System.out.print("what is a6? = ");
        a6 = input.nextInt();
        System.out.println("a6 = " + a6);

    }
}
