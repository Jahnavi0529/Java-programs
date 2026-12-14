package array;

public class two_arrays_equal_or_not {

	public static void main(String[] args) {
		 int a1[]= {1,2,3,4};
		 int a2[]= {1,2,3,5};
		 int s1=a1.length;
		 int s2=a2.length;
		 boolean flag=true;
		 if(s1==s2) {
			 for(int i=0;i<s1;i++) 
			 {
					 if(a1[i]!=a2[i]) 
					 {
						 flag=false;
				 }
					 }
			 }
					 else 
					 {
						 System.out.println("Not Equal");		
					 }
		 if(s1==s2) {
			 if(flag) {
				 System.out.println("Equal");
			 }
			 else {
				 System.out.println("Not equal");
			 }
		 }
		 }}
