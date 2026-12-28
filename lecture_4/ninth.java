package lecture_4;

public class ninth {
    public static void main (String [] args){
        int age = 20;
        int marks = 75;

        System.out.println(( age > 18) && ( marks > 60)); // age is greater than 18 and marks are greater than 60
        System.out.println(( age < 18) || ( marks > 80)); // age is less than 18 or marks are greate than 80
        System.out.println(!( age == 20));  // age is not equal 20 ( in logical not is written as (!(age == 20))
    }
}
