package ch08;

public class ForSolve {
    public static void main(String[] args){
        int sum1 =0;
        for(int i=0; i<= 100; i++){
            sum1+= i;
        }
        System.out.println("sum1 =" + sum1);

        int sum2 = 0;
        for(int i=1; i<=100; i+=2){
            sum2 += i;
        }
        System.out.println("sum2 = " +sum2);
        int sum3 = 0;
        for(int i=0; i<=100; i+=2) {
            sum3 += i;
        }
        System.out.println("sum3 = " + sum3);
    }
}
