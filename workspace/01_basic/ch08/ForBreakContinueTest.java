package ch08;

public class ForBreakContinueTest {
    public static void main(String[] args) {
        // continue를 이용한 홀수 합계
        int sum = 0;
        for (int i = 0; i <= 100; i++) {
            if (i % 2 == 0) {
                continue;
            }
            sum += i;
        }
        System.out.println("1~100 홀수 합계 : " + sum);

        sum =0;
        int num =1;
        while(true){
            sum += num;
            num ++;
            if(num > 100){
                break;
            }
        }
        System.out.println("1~100 합계 : " +sum);
    }
}
