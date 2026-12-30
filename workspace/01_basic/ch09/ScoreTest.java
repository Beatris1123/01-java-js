package ch09;


// 국영수 점수를 이용해 총점과 평균 계산
public class ScoreTest {
    public static void main(String[] args){
        int haruKor = 100;
        int haruEng = 90;
        int haruMath = 85;

        int namuKor = 90;
        int namuEng = 80;
        int namuMath = 75;

        int haruSum = haruEng + haruMath + haruKor;
        double haruAvg = haruSum/3.0;
        haruAvg = Math.round(haruAvg);
        System.out.println("하루 총점 : " + haruSum);
        System.out.println("하루 평균 : " + haruAvg);

        int namuSum = namuEng + namuMath + namuKor;
        double namuAvg = namuSum/3.0;
        namuAvg = Math.round(namuAvg);
        System.out.println("나무 총점 : " + namuSum);
        System.out.println("나무 평균 : " + namuAvg);

        int totalSum = namuSum + haruSum;
        double totalAvg = totalSum / (3 * 2.0);
        totalAvg = Math.round(totalAvg);
        System.out.println("전체 총점 : " + totalSum);
        System.out.println("전체 평균 : " + totalAvg);


    }

}
