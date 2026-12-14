package Enumerations;
import java.util.*;
public class enumerations {

	public static void main(String[] args) {
	//	ArrayList<String> v=new ArrayList<>();    // not possible for non-legacy classes 
      	Vector<String> v=new Vector<>();
		
		v.add("a");
		v.add("b");
		v.add("c");
		v.add("d");
		
//		Iterator<String> i=v.iterator();
//		while(i.hasNext())
//		{
//			System.out.println(i.next());
//		}
	
		Enumeration<String> e=v.elements();
		while(e.hasMoreElements())
		{
			System.out.println(e.nextElement());
		}
		
		


	}

}
