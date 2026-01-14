package whileText;

import java.util.Scanner;

public class Example06 {

	public static void main(String[] args) {
		int cnt, num;
		boolean run = true;
		String str = ""; 
		Scanner scan = new Scanner(System.in);
		
		while(run) {
			System.out.println("------------------------------------------");
			System.out.println("1.빵 개수만 선택 | 2.빵 개수와 종류 선택 | 3.종료");
			System.out.println("------------------------------------------");
			System.out.print("선택>>");
			
			num=Integer.parseInt(scan.nextLine()); //1. 2. 3
			
			if (num == 1 ) {
				System.out.println("빵 개수 입력 : ");
				int count = Integer.parseInt(scan.nextLine()); 
				
				for (int i = 1; i <= count; i++) {
			        System.out.println("빵" + i + "개");
			    }

			    System.out.println("빵" + count + "개가 완성 되었습니다.");
				
			}else if (num == 2 ) {
				System.out.println("빵 개수 입력 : ");
				int count = Integer.parseInt(scan.nextLine());
				
				System.out.print("종류 선택 : ");
                String type = scan.nextLine();
				
                for (int j = 1; j <= count; j++) {
                    System.out.println(type + "빵" + j + "개");
                }

                System.out.println("요청하신 " + count + "개의 " + type + "빵이 완성 되었습니다.");
				
			}else if (num == 3 ) {
				System.out.println("종료를 선택하셨습니다.");
				run=false;
				
			}else {
				System.out.println("잘못된 서비스 번호를 선택하셨습니다.");
				
			}//if

		}

	}
	
}
