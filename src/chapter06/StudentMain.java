package chapter06;

public class StudentMain {

	public static void main(String[] args) {
		
		// 기본생성자를 이용한 student1 객체 생성
		Student_07 student1 = new Student_07();
		
		//이름 주소를 입력하고 출력(showStudentInfo)
		student1.studentName="권땡땡";
		student1.address="종로구";
		student1.showStudentInfo();		
		
		 System.out.println();
		//생성자를 이용한 이름 주소 초기화 student2
		 Student_07 student2 = new Student_07("박땡땡", 2, "강남구");
		//출력(showStudentInfo)
		student2.showStudentInfo();
				
		System.out.println();
		
		//getter/setter를 이용한 초기화 student3
		Student_07 student3 = new Student_07();
		student3.setStudentName("김떙땡");
		student3.setAddress("강서구");
		
		//출력(showStudentInfo)
		student2.showStudentInfo();
		
		System.out.println();		
		//getStudentName / getAddress
		System.out.println(student3.getStudentName());
		System.out.println(student3.getAddress());
	}

}
