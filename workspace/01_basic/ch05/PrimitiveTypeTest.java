package ch05;

public class PrimitiveTypeTest {
    public static void main(String[] args) {
        int age; // 1. 변수 선언
        age = 25; // 2. 변수에 값 할당

        System.out.println(age);
        age = 30;
        System.out.println(age);

        byte b = 127;
        System.out.println(b);

        short s = 10000;
        System.out.println(s);

        int num = 1000000000;
        System.out.println(num);

        long bigNum = 1000000000000L;
        System.out.println(bigNum);

        final double PI= 3.1415926535;
        System.out.println(PI);

        System.out.println(PI * 5 * 5);

        float shortP1 = 3.14F;
        System.out.println(shortP1);

        boolean isGood = true;
        System.out.println(isGood);

        char grade = 'A';
        System.out.println(grade);

        String firstName = "멋쟁이";
        String lastName = "사자처럼";

        System.out.println(firstName + ' ' + lastName);

        System.out.println(PI * 6 * 6);
    }
}
