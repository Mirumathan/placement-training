package inheriteance;
class Father{
	int money=2000;
	void showMoney() {
		System.out.println("father has Rs: "+money);
	}
	
}
class Son extends Father{
	void useMoney() {
		System.out.println("Son is using money");
	}
}

public class single_inheritance1 {

	public static void main(String[] args) {
		Son s  =new Son();
		s.showMoney();
		s.useMoney();
		// TODO Auto-generated method stub

	}

}
