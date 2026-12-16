package digitextractionprogram;

public class reverse {

	public static void main(String[] args) {
		int n=1234;
		int rev=0;
		while(n>00) {
			int rem=n%10;
			rev=rev*10+rem;
			n=n/10;
		}
		System.out.println(rev);
		

	}

}
