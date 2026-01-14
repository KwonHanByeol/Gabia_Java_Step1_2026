package chapter06;

import java.util.Random;

public class UpDown {
	
	private int answer;
	private int count;
	
	public UpDown() {
		Random random = new Random();
		answer = random.nextInt(50) + 1;
		count = 0;
	} 
	
	public String checkNumber(int input) {
		
		if (input < 1 || input > 50) {
			return "범위초과";
		}
		
		count ++;
		
		if (input > answer) {
			return "DOWN";
		} else if (input < answer) {
			return "UP";
		} else {
			return "정답";
		}
	}
	
	public int getCount() {
		return count;
	}
	
}