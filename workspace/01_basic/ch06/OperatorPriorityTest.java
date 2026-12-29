package ch06;

public class OperatorPriorityTest {
    public static void main(String[] args){
        int result1 = 5 + 3 * 2;
        System.out.println("result = " + result1);

        // 괄호를 사용하면 우선순위를 1순위로 높일 수 있음
        int result2 = (5 + 3) * 2;
        System.out.println("result = " + result2);

        boolean result3 = (10 > 5) && (3 < 1);
        System.out.println("result = " + result3);
    }
}
