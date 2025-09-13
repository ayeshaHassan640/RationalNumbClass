package LabTask07;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1st numerator and denominator");

        RationalNums r1 = new RationalNums(sc.nextInt(), sc.nextInt());
        System.out.println("Enter 2nd numerator and denominator");
        RationalNums r2 = new RationalNums(sc.nextInt(), sc.nextInt());

        System.out.println("r1:" + r1);
        System.out.println("r2:" + r2);

        Calculations calc = new Calculations();

        System.out.println("Addition = " + calc.add(r1, r2));
        System.out.println("Subtraction=" + calc.sub(r1, r2));
        System.out.println("Multiplication=" + calc.multi(r1, r2));
        System.out.println("Division=" + calc.div(r1, r2));
    }
}
