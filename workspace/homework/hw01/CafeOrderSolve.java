package hw01;

import java.util.Scanner;

public class CafeOrderSolve {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int totalPrice = 0;

        while (true) {
            System.out.println("1. 아메리카노(3000) | 2. 카페라떼(3500) | 3. 바닐라라떼(4000) | 0. 주문 종료");
            System.out.print("메뉴 번호 입력 : ");
            int orderNum = sc.nextInt();

            if (orderNum == 0) {
                break;
            }

            int price = 0;

            switch (orderNum) {
                case 1:
                    price = 3000;
                    break;
                case 2:
                    price = 3500;
                    break;
                case 3:
                    price = 4000;
                    break;
                default:
                    System.out.println("잘못된 메뉴 번호입니다.");
                    continue;
            }

            System.out.print("수량 입력 : ");
            int quantity = sc.nextInt();

            if (quantity < 1) {
                System.out.println("수량은 1개 이상 입력해 주세요.");
                continue;
            }

            totalPrice += price * quantity;
        }

        int discountPrice = (totalPrice >= 15000) ? (int) (totalPrice * 0.1) : 0;
        int finalPrice = totalPrice - discountPrice;

        System.out.println("총 주문 금액 : " + totalPrice + "원");
        System.out.println("할인 금액 : " + discountPrice + "원");
        System.out.println("최종 결제 금액 : " + finalPrice + "원");

        sc.close();
    }
}
