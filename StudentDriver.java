package objectClass;

public class StudentDriver {
	
	public static void main(String[] args) {
		
		Student s1 = new Student("Jayash", "JIT", 424, "BTech", "CSE");
		Student s2 = new Student("Jayash", "JIT", 424, "BTech", "CSE");
		
		//toString()
		System.out.println(s1);
		System.out.println(s1.toString());//overriden method
		System.out.println(".....................");
		//equals()
		System.out.println(s1 == s2);
		System.out.println(s1.equals(s2));// overriden method
		
		System.out.println(".....................");
		//hashCode()
		System.out.println(s1.hashCode() == s2.hashCode());
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
	}

}
 