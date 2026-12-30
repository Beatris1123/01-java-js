package ch08;

public class WhileSalaryTest {
    public static void main(String[] args){
        int month = 1; //근무 월수
        int salary = 1; //월급

        while(salary < 100000000){
            salary *= 2;
            month ++;
        }
        System.out.println(month + "달의 월급 : " + salary);
    }
}
