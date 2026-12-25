package string;

public class Count_strings_ending_particular_character {

	public static void main(String[] args) {
		String[] arr= {"Apple","Banana","Orange","Mango","Ice"};
		int count =0;
		char ch ='e'
				;
		for(int i=0;i<arr.length;i++) {
			if(arr[i].isEmpty()) {
				continue;
			}
			if(arr[i].charAt(arr[i].length()-1)==ch) {
				count++;
			}
		}
		System.out.println(count);

	}

}
