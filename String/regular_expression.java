package string;
import java.util.regex.*;

public class regular_expression {

	public static void main(String[] args) {
		String s="Hello123";
		Pattern p=Pattern.compile("[\\D]+");
		Matcher m=p.matcher(s);
		if(m.find()) {
			System.out.println("Number found:"+m.group());
			
		}

	}

}
