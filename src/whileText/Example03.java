package whileText;

import java.util.Scanner;

public class Example03 {

	public static void main(String[] args) {
		
		boolean run = true; //switch
		int balance=0; //예금(+), 출금(-)
		Scanner scan=new Scanner(System.in);
		
		
		while(run) {
			
			System.out.println("-------------------------------------");
			System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
			System.out.println("-------------------------------------");
			System.out.print("선택> ");
			
			int number = scan.nextInt();
			
			switch (number) {
		    case 1:
		        System.out.println("예금액> ");
		        balance += scan.nextInt();
		        break;
		    case 2:
		        System.out.println("출금액> ");
		        int money = scan.nextInt();
                if (money > balance) {
                    System.out.println("잔액 부족");
                } else {
                    balance -= money;
                    System.out.println("출금 완료");
                }
		        break;
		    case 3:
		        System.out.println("잔고> " + balance);
		        break;
		    default:
		    	run = false;
		    	System.out.println("종료");
		       
		}//switch
			System.out.println("프로그램 종료");
			
		}//while
		
	}

}


