package Enum;
import java.util.*;
public class enumdata {
//       enum days
//       {
//			monday,tuesday,wednesday,thursday,friday,saturday,sunday;
//	   }
		public static void main(String[] args) {
		//	days d=days.tuesday;
		//	System.out.println(d);
			
		//	// enum with switch
//			switch(d)
//			{
//			case monday:
//				System.out.println("Its monday");
//				break;
//			case tuesday:
//				System.out.println("Its tuesday");
//				break;
//			case wednesday:
//				System.out.println("Its wednesday");
//				break;
//			case thursday:
//				System.out.println("Its thursday");
//				break;
//			case friday:
//				System.out.println("Its friday");
//				break;
//			case saturday:
//				System.out.println("Its saturday");
//				break;
//			case sunday:
//				System.out.println("Its sunday");
//				break;
//			}
			
	//		//enum with values
//			for(days dd:days.values())
//			{
//				System.out.println(dd);
//			}
	
			
	//		// enum with ordinal
			
		//	System.out.println(days.tuesday.ordinal());
			
       //			// string to enum conversion
//			days d=days.valueOf("monday");
//			System.out.println(d);
			
//			// enum using method
//			enum days
//		       {
//					monday,tuesday,wednesday,thursday,friday,saturday,sunday;
//				
//				public void display()
//				{
//					System.out.println("The given day is " + this);
//				}
//				}
//			days.sunday.display();
			
     //	   // enum with field values 
//			enum days
//			{
//				monday(1),tuesday(2),wednesday(3),thursday(4),friday(5),saturday(6),sunday(7);
//				
//				int number;
//				days(int number)
//				{
//					this.number=number;
//				}
//			}
//			System.out.println(days.sunday.number);
			
			// enum with constructor
			enum status
			{
				FAIL(505),PENDING(1),DONE(506);
				int num;
				status(int num)
				{
					this.num=num;
				}
				
			}
		//	System.out.println(status.FAIL.num);
			
			
			// enum with collections
			
			ArrayList<Object> a=new ArrayList<>();       // at generics if we use status it will only store enum values we cant use the field value. if we want to store any type of value we use the datatype called "Object".
			LinkedList<Object> l=new LinkedList<>();
			Vector<Object> v=new Vector<>();
			a.add(status.DONE.num);
			a.add(status.PENDING.num);
			a.add(status.FAIL.num);
			
			System.out.println(a);
			
			
			
			
			
			
			
			
			
			
			
			   }
			
	}


