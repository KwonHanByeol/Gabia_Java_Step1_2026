package chapter06;

public class StudentInfoMain {

	public static void main(String[] args) {
		
		//오버로드 생성자
		StudentInfo_06 studentgwon=new StudentInfo_06(2302612, "권한별", 22, "서울");
		
		//출력
		System.out.println(studentgwon.studentID);
		System.out.println(studentgwon.grade);
		System.out.println(studentgwon.address);
		
		
		System.out.println(studentgwon.getStudentName());
		
		//기본생성자
		StudentInfo_06 studentKim=new StudentInfo_06();
		studentKim.setStudentName("김떙땡");
		System.out.println(studentKim.getStudentName());
		
		studentKim.address="제주도";
		System.out.println(studentKim.address);
	}

}
