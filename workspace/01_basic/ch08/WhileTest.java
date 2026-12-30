package ch08;

public class WhileTest {
    public static void main(String[] args){
        int num = 5;
        int i = 1;
        int sum = 0;

        while(i <= num){
            sum = sum + i;
            i++;
        }
        System.out.println("1부터" + num + "까지이 합계 : " + sum);
    }
}
