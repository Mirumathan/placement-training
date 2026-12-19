package arrays;
import java.util.*;

public class adam_number {
	public static int reverse(int n){
		int rev=0;
		while(n>0) {
			rev=rev*10+n%10;
			n=n/10;
			
		}
		return rev;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		int square=n*n;
		int rev=reverse(n);
		int revsquare=rev*rev;
		if(square==reverse(revsquare)) {
			System.out.println("Adam number");
		}else {
			System.out.println("Not adam");
		}
		

	}

}
