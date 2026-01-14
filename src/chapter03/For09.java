package chapter03;

public class For09 {

	public static void main(String[] args) {
		
		int x = 500, y = 1000, z = 300; 
		
		System.out.println("===연필===");
		for (int i =1; i <=5; i++) {
			System.out.println("연필 "+i+"개: "+(i*x)+"원");
		}
		System.out.println();
		
		System.out.println("===공책===");
		for (int i =1; i <=5; i++) {
			System.out.println("공책 "+i+"개: "+(i*y)+"원");
		}
		System.out.println();
		
		System.out.println("===지우개===");
		for (int i =1; i <=5; i++) {
			System.out.println("지우개 "+i+"개: "+(i*z)+"원");
		}
		System.out.println();

	}
}


