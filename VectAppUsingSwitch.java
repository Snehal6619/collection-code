/*Q1. WAP to create a Vector and store  5 values in it and perform the following task?
  
	Case 1: add new element 
	Case 2: view element
	Case 3: Search Element 
           Case 4: remove element using index */

import java.util.*;
public class VectAppUsingSwitch
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);

		Vector v = new Vector();
		v.add(10);
		v.add(20);
		v.add(30);
		v.add(40);
		v.add(50);

          	System.out.println("1. Add new element");
                System.out.println("2. View elements");
                System.out.println("3. Search element");
                System.out.println("4. Remove element using index");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
		int choice=sc.nextInt();
		switch(choice)
		{
			case 1:
					System.out.println("Enter Add new element");
					int add=sc.nextInt();
					v.add(add);
				break;
		
			case 2:
					System.out.println("View elements ");
					Iterator i=v.iterator();
					while(i.hasNext())
					{
						Object obj1=i.next();
						System.out.println(obj1);
					}
				break;
		
			case 3:
					System.out.println("Search elements");
					System.out.println("Enter element to be search=");
					int value=sc.nextInt();
					boolean b=v. contains(value);
					if(b)
					     System.out.println("Element  found");
					else
						System.out.println("Element not found");
					break;

			case 4:
					System.out.println("Enter element to be remove=");
					int ele=sc.nextInt();
					v.remove(ele);
				break;
	
			case 5:
					System.exit(0);
				break;

			 default:
                    			System.out.println("Invalid choice");
		}
	}
}

