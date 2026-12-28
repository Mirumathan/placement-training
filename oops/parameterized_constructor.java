package oops;
class Student1{
	int id;
	String name;
	Student1(int i,String n){
		id =i;
		name=n;
	}
	void display() {
		System.out.println("ID:"+id);
		System.out.println("Name:"+name);
	}
}

public class parameterized_constructor {

	public static void main(String[] args) {
		Student1 s1=new Student1(101,"saliq");
		Student1 s2=new Student1(102,"mathan");
		Student1 s3=new Student1(103,"shiek");
		s1.display();
		s2.display();
		s3.display();
		// TODO Auto-generated method stub

	}

}
