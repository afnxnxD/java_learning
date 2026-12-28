package lecture_4;

public class eightth {
    public static void main(String [] args){
        int a = 12;

        a &= 10;
        a |= 5;
        a ^= 3; // final value of all bitwise compound assignment operators

        System.out.print(a);
    }
}
