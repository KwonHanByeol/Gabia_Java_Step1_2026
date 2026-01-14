package chapter06;

public class TakeTrans_08 {

	public static void main(String[] args) {
		
		// 학생 2명 생성(studentJames, studentTom)
		StdInfo studentJames = new StdInfo("James", 20000);
		StdInfo studentTom = new StdInfo("Tom", 23000);
				
		//studentJames가 bus100번 버스 타기
		Bus bus100 = new Bus(100);
		studentJames.takeBus(bus100);
		//학생 잔액 확인
		studentJames.showinfo();		
		//버스 수입
		bus100.showinfo();		
		System.out.println("---------------------------");
		
		//studentTom가 bus999번 버스 타기
		Bus bus999 = new Bus(999);
		studentTom.takeBus(bus999);				
		//학생 잔액 확인
		studentTom.showinfo();	
		//버스 수입
		bus999.showinfo();
		
		System.out.println("---------------------------");
		Subway subwayGreen = new Subway("2호선");
		studentJames.takeSubway(subwayGreen);
		//정보확인
		studentJames.showinfo();
		subwayGreen.showinfo();
		
		System.out.println("---------------------------");
		Subway subwayOrange = new Subway("3호선");
		studentTom.takeSubway(subwayOrange);
		//정보확인
		studentTom.showinfo();
		subwayOrange.showinfo();		
		
	}
	
}
