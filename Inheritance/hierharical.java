package inheriteance;
class animal{
	void eat() {
		System.out.println("Animal is eating");
	}
}
class dog extends animal{
	void bark() {
		System.out.println("dog barks");
	}
}
class cat extends animal{
	void meow() {
		System.out.println("cat can meow");
	}
}


public class hierharical_inheritance {

	public static void main(String[] args) {
		
				dog d1 = new dog();
				d1.eat();
				d1.bark();
				cat c1 = new cat();
				c1.eat();
				c1.meow();

	}

}
