package string;
import java.util.regex.*;
import java.util.*;

public class validate_mobile_no {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter mobile number:");
		String mobile = sc.nextLine();
		if(mobile.matches("[0-9]{10}")) {
			System.out.println("valid");
		}else {
			System.out.println("invalid");
		}
		

	}

}
