package whileText;

public class WhileTest01 {

	public static void main(String[] args) {
		
		while(true) {
			
			int sum = 0;
		    int num = 1;

		    while (true) {
		        sum += num;   // 누적 합
		        num++;        // 숫자 증가

		        if (num > 100) {
		            break;    // 100 넘어가면 종료
		        }
		    }

		    System.out.println("1부터 100까지의 합: " + sum);
		    System.out.println("프로그램 종료");
		}
	}
	
}
