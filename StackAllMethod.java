/*Example using a stack
Case 1: add element in stack
Case 2: remove element from stack
Case 3: view all elements of stack 
Case 4: search element from stack
*/

import java.util.*;
public class StackAllMethod
{
          public static void main(String x[])
          {
                                       Stack s = new Stack();
		   
			do{
					 Scanner sc = new Scanner(System.in);

 					System.out.println("1:Push");
                      			System.out.println("2:Pop");
					System.out.println("3:View");
					System.out.println("4:Search");
					System.out.println("5:Exit");
   					System.out.println("Enter your choice");
					int choice=sc.nextInt();
					switch(choice)
					{
        						case 1:
									System.out.println("Enetr value in stack");
									int value=sc.nextInt();
									s.push(value);
									break;
								
							case 2:
									boolean b=s.isEmpty();
									if(b)
									       System.out.println("Stack is empty");
									else
										System.out.println("Remove value is"+s.pop());
									break;

							case 3:
								      Iterator i=s.iterator();
								      while(i.hasNext())
								      {
										Object obj=i.next();
										System.out.println(obj);
          							      }
								     break;
						      
  							 case 4:
						                      System.out.println("Enetr value in stack");
								      value = sc.nextInt();
								      int location =s.search(value);
								       if(location!=-1)
									{
										System.out.println("Your element distance from top"+location);
									}
									else
										System.out.println("Element not found");
									break;
		
							case 5:
							              System.out.println(exit(0));
									break;


							default:
									System.out.println("Wrong choice");
					}
                            }while(true);
          }
}