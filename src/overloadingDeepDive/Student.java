package overloadingDeepDive;

public class Student {

	private String name;
	private int age;
	private String course;
	private double gpa;

	public Student() {
		this("Unknown", 10);
	}

	public Student(String name, int age) {
		this(name, age, "Undeclared", 10.0);
	}

	public Student(String name, int age, String course, double gpa) {
		this.name = name;
		this.age = age;
		this.course = course;
		this.gpa = gpa;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", course=" + course + ", gpa=" + gpa + "]";
	}

	public static void main(String[] args) {
		Student student = new Student();
		Student student2 = new Student("Jitendra", 19);
		Student student3 = new Student("Kashyap", 21, "Computer Science", 9.3);

		System.out.println(student);
		System.out.println(student2);
		System.out.println(student3);

	}

}
