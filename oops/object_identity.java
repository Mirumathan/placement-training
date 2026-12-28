package oops;
class student{
	int id;
	String name;
}

public class object_identity {

	public static void main(String[] args) {
		student s1=new student();
		  student s2=new student();
		  s1.id=101;
		  s2.id=101;
		  s1.name="mathan";
		  s2.name="mathan";
		  System.out.println(s1==s2);
		

	}

}
