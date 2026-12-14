package array;

public class separate_even_odd_position_values {

	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5,6};
		int size=arr.length;
		for(int i=0;i<size;i++) {
			if(i%2==0) {
				System.out.println("Even position num in array="+i);
			}
			else {
				System.out.println("Odd position num in array="+i);
			}
			
		}

	}

}
