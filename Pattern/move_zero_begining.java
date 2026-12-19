package arrays;

public class move_zero_begining {

	public static void main(String[] args) {
		int arr[]= {0,5,0,3,8,0,7};
		int n=arr.length;
		int j=n-1;
		for(int i=n-1;i>=0;i--) {
			if(arr[i]!=0) {
				int temp=arr[i];
				arr[i]=arr[j];
				arr[j]=temp;
				j--;
			}
		}
		for(  int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}

	}

}
