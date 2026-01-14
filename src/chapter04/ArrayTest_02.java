package chapter04;

public class ArrayTest_02 {

	public static void main(String[] args) {
		
		double[] data = new double[5]; // 방이 남는건 괜찮지만 5개보다 많으면 오류남
		
		//3개만 요소대입
		data[0]=10.0;
		data[1]=20.0;
		data[2]=30.0;
		
		double toTal=1.0; // 0으로 하면 곱하기 했을 때 값이 0이 나오니까 1로 줌
		
		for(int i=0; i<data.length; i++) {
			System.out.println(data[i]);
			toTal *= data[i];
		}//for
		
		System.out.println("Total: " + toTal);
		

	}

}
