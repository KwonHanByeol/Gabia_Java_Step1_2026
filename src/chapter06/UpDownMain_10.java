package chapter06;

import java.util.Scanner;

public class UpDownMain_10 {

	public static void main(String[] args) {
		int select;
		String check;
		
		//객체생성
		UpDown updown = new UpDown();		
		Scanner scan = new Scanner(System.in);
		
		while(true) {
			System.out.print("숫자를 입력하세요(1~50): ");
			select = scan.nextInt();
			
			String result = updown.checkNumber(select);
			
			if(result.equals("정답")) {
				 System.out.println(updown.getCount() +"회 만에 정답!!");
				 
				 break;
			} else {
				System.out.println(result);
			}

		}
		
		scan.close();

	}
}
