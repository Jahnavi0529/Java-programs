package DAY1;

public class fizzbuzz_no_loop {

	public static void main(String[] args) {
		for(int i=1;i<=15;i++) {
			System.out.println(i%15==0?"fizzbuzz":i%3==0?"fizz":i%5==0?"buzz":i);
		}

	}

}
