package string;

public class Count_strings_starting_vowels {

	public static void main(String[] args) {
		String[] arr= {"Apple","Mongo","Banana","Orange","Ice"};
		int count =0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i].isEmpty()) {
				continue;
			}
			char ch =arr[i].toLowerCase().charAt(0);
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				count++;
			}
		}
		System.out.println("Count:"+count);

	}

}