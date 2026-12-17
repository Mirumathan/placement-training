package arrays;

public class array_minimum {

	public static void main(String[] args) {
		int arr[]= {40,30,10,80,60};
		int min=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		System.out.println(min);

	}

}
