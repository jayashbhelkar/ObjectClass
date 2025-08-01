package objectClass;

public class Student {
	
	String name;
	String college;
	int rollNo;
	String degree;
	String stream;
	
	public Student() {
		// TODO Auto-generated constructor stub
	}

	public Student(String name, String college, int rollNo, String degree, String stream) {
		super();
		this.name = name;
		this.college = college;
		this.rollNo = rollNo;
		this.degree = degree;
		this.stream = stream;
	}
	
	public String toString() {
		
		return "Name : "+name+" , College : "+college+" , Roll No. : "+rollNo+" , Degree : "+degree+
				" , Stream : "+stream;
	}
	
	public boolean equals(Object o) {
		
		Student s = (Student)o;
		
		if (this.name == s.name && this.college == s.college && this.rollNo == s.rollNo &&
				this.degree == s.degree && this.stream == s.stream) {
			return true;
		}
		return false;
	}
	
	public int hashCode() {
		
		return rollNo+name.hashCode()+college.hashCode()+degree.hashCode()+stream.hashCode();
	}
	

}
