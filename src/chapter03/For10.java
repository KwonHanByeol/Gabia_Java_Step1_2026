package chapter03;

public class For10 {

	public static void main(String[] args) {
		
		for(int item = 1; item <=3; item++) {
			
			String name = "";
			int price = 0;
			
			if (item == 1) {
				name = "전사";
				price = 1000;
			} else if (item == 2) {
				name = "마법사";
				price = 1500;
			} else {
				name = "궁수";
				price = 1200;
			}
			
			System.out.println("=== " + name + " ===" );
			
			int totalGold = 0;

            // 레벨 1 -> 5
            for (int level = 1; level < 5; level++) {
                int Gold = price * level;
                totalGold += Gold;

                System.out.println(
                    "레벨 " + level + " -> " + (level + 1) +
                    ": " + Gold + "골드, 누적: " + totalGold + "골드"
                );
            }

            System.out.println(name + " 총 획득 골드: " + totalGold + "골드");
            System.out.println();
			}
		
		 System.out.println("게임 끝! 모험을 즐기세요!");
		} 
	
		
}






