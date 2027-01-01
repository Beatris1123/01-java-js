package hw01;

import java.util.Scanner;

public class UpDownGameSolve {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int randomNum = (int)(Math.random() * 50) + 1;
        int count = 0;

        while(true){
            System.out.print("1~50 사이 숫자 입력 : ");
            int guess = sc.nextInt();

            if(guess < 1 || guess > 50){
                System.out.println("1부터 50사이의 점수를 입력해주세요.");
                continue;
            }
            count++;

            if(guess > randomNum){
                System.out.println("DOWN");
            }
            else if(guess < randomNum){
                System.out.println("UP");
            }
            else {
                System.out.println("정답입니다!" + count + "번 만에 맞혔습니다.");
                break;
            }

        }
        sc.close();
    }
}
