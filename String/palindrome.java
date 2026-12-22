package string;

import java.util.*;
public class validate_email {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter mail:");
		String mail=sc.nextLine();
		if(mail.matches("[a-zA-Z0-9]+@[a-zA-z0-9]+\\.[a-zA-z]{3}")) {
			System.out.println("mail valid");
		}else {
			System.out.println("invalid mail");
		}

	}

}
