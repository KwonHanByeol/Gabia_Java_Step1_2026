package whileText;

import java.util.Scanner;
public class Example01 {

	public static void main(String[] args) {
		/* 사용자가 "No"를 입력하기 전까지
		 계속해서 메시지를 입력받고, 출력하는 프로그램을 만드세요.
		 (d0-while사용)*/
		
		Scanner scan=new Scanner(System.in);
		System.out.println("메세지를 입력하세요");
		System.out.println("종료하려면 no를 입력하세요");
		
		
		String inputString;
		
		do {
			System.out.print("> ");
            inputString = scan.nextLine();   // 문자열 입력
            System.out.println(inputString);
        } while (!inputString.equals("no")); // no 입력 시 종료

        System.out.println("프로그램 종료");
        scan.close();
        
	}

}



       
