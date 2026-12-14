package Enum;
import java.util.*;
class a
{
	int roll;
	String name;
	double marks;
	a(int roll, String name,double marks){
		this.roll=roll;
		this .name=name;
		this.marks=marks;
	}
	@Override
	public String toString() {
		return roll+" "+name+" "+marks+" ";
	}
}


// based on roll
//	class sortbyrol implements Comparator<a>
//	{
//	@Override
//	public int compare(member m1,member m2) {
//	//	return -1;
//		return Integer.compare(m1.roll, m2.roll);
//	}
//	
//}


// based on name
//class sortbyname implements Comparator<a>
//{
//	@Override
//	public int compare(a m1,a m2) {
//	
//		return m1.name.compareTo(m2.name);
//	}
//}

// based on marks
class sortbymarks implements Comparator<a>
{
	public int compare(a m1,a m2) {
	
		return Double.compare(m1.marks,m2.marks);
	}
}
public class comparator {

	public static void main(String[] args) {
//		 int arr[]={2,1,6,5};
//		 
//		 System.out.println(arr);
//		Arrays.sort(arr); // normal sorting
//		System.out.println(Arrays.toString(arr));
//		
//	//	collections sorting
//	Integer arr[]= {2,1,4,3};
//		ArrayList<Integer> a=new ArrayList<>(Arrays.asList(arr));
//		Collections.sort(a);
		
		a arr[]= {new a(104,"yashu",96.25),
				new a(103,"monish",95.2),
				new a(101,"lavanya",99.7),
				new a(100,"murali",91.6)
		};
	//	Arrays.sort(arr,new sortbyrol());
	//	Arrays.sort(arr,new sortbyname());
		Arrays.sort(arr,new sortbymarks());
		System.out.println(Arrays.toString(arr));

	}
}

