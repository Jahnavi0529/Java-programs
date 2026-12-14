package array;

public class enhancedforloop_avg {

	public static void main(String[] args) {
		
		int arr[]= {1,2,3,4,5};
		int sum=0;
		int size=arr.length;
		for(int a:arr) {
			sum=sum+a;
		}
		System.out.println("Average="+(sum/size));

	}

}
