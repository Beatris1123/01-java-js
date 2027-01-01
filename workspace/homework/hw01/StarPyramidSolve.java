package hw01;

import java.util.Scanner;

public class StarPyramidSolve {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int height;
       do{
           System.out.print("피라미드 층수 입력(1~10) : ");
           height = sc.nextInt();

           if(height< 1 || height > 10){
               System.out.println("1부터 10 사이의 숫자를 입력해 주세요. ");
           }
       }
       while(height< 1 || height > 10);

       for(int i=0; i<=height; i++){
           for(int j=0; j<height-i; j++){
               System.out.print(" ");
           }
           for(int k=0; k<2*i-1; k++){
               System.out.print("*");
           }
           System.out.println();
       }
       sc.close();

    }
}
