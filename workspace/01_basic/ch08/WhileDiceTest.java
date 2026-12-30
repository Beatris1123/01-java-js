package ch08;

public class WhileDiceTest {
    public static void main(String[] args){
        int num = 0;
        int count = 0;

        while(num != 6) { // 주사위 숫자가 6이 될때까지
            // 주사위 던지기
            num = (int)(Math.random() * 6) +1;
            count++;
        }
        System.out.println("count : " + count + ", 주사위 : " + num );
    }
}
