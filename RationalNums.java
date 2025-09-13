package LabTask07;

public class RationalNums {
    int numerator;
    int denominator;

    //Constructor
    public RationalNums(int numerator, int denominator){
        if (denominator==0){
            System.out.println("Enter num except zero");
            return;
        }
        this.numerator=numerator;
        this.denominator=denominator;
        simplify(); // fraction ko reduce kar dega
    }

    //Getter for numerator
    public int getNumerator(){
        return numerator;
    }
    //Getter for denominator
    public int getDenominator(){
        return denominator;
    }
    //Setter for numerator
    public void setNumerator(int numerator){
        this.numerator=numerator;
        simplify();
    }
    //Setter for denominator
    public void setDenominator(int denominator){
        if (denominator==0){
            System.out.println("Denominator cannot be zero!");
            return;
        }
        this.denominator=denominator;
        simplify();
    }

    // gcd function
    private int gcd(int a, int b) {
        int gcd = 1;
        for (int i = 1; i <= a && i <= b; i++) {
            if (a % i == 0 && b % i == 0) {
                gcd = i;
            }
        }
        return gcd;
    }

    // simplify function
    private void simplify() {
        int gcdValue = gcd(Math.abs(numerator), Math.abs(denominator));//gcd(a,b) highest common divisor nikalta hy
        numerator = numerator / gcdValue;
        denominator = denominator / gcdValue;

        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
    }

    @Override
    public String toString(){
        return "(" + numerator + "/" + denominator + ")";
    }
}
