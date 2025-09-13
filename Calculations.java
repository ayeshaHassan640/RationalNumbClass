package LabTask07;

public class Calculations {
    //Function of addition
    public RationalNums add(RationalNums r1, RationalNums r2 ){
        int newNum = r1.numerator * r2.denominator + r2.numerator * r1.denominator;
        int newDen = r1.denominator * r2.denominator;
        return new RationalNums(newNum, newDen);
    }
    //Function of subtraction
    public RationalNums sub(RationalNums r1, RationalNums r2){
        int newNum = r1.numerator * r2.denominator - r2.numerator * r1.denominator;
        int newDen = r1.denominator * r2.denominator;
        return new RationalNums(newNum, newDen);
    }
    //Function of multiplication
    public RationalNums multi(RationalNums r1, RationalNums r2){
        int newNum = r1.numerator * r2.numerator;
        int newDen = r1.denominator * r2.denominator;
        return new RationalNums(newNum, newDen);
    }
    //Function for division
    public RationalNums div(RationalNums r1, RationalNums r2){
        int newNum = r1.numerator * r2.denominator;
        int newDen = r1.denominator * r2.numerator;
        return new RationalNums(newNum, newDen);
    }
}
