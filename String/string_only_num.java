package string;

public class string_only_num {

	public static void main(String[] args) {
		String s="12345";
		if(s.matches("[0-9]+")) {
			System.out.println("only numbers");
		}else {
			System.out.println("contain other characters");
		}

	}

}
