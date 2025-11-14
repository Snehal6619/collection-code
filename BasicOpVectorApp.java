import java.util.*;
public class BasicOpVectorApp
{
           public static void main(String x[])
           {
                    Vector v=new Vector();
                    Scanner sc = new Scanner(System.in);
                    do{
                               System.out.println("1:Add new element in vector");
                               System.out.println("2: View All element");
                               System.out.println("3:search element using index");
                               System.out.println("4:search element using contains");
                              System.out.println("5:remove element using indexing");
                               System.out.println("6:Travel collection in backward direction");
                               System.out.println("Enetr your choice");
                               int choice=sc.nextInt();
                               switch(choice)
                               {
                                        case 1:
                                                     System.out.println("Enetr value");
                                                     int value=sc.nextInt();
                                                     boolean b=v.add(value);
                                                     if(b)
                                                     {
                                                                System.out.println("Element added");
                                                      }
                                                     else
                                                                System.out.println("not added element");
                                                     break;


                                           case 2:
                                                       for(Object obj:v)
                                                       {
                                                               System.out.println(obj);
                                                       }   
                                                      break;


                           
                                            case 3:
                                                         System.out.println("Enter value to be search=");
                                                         value =sc.nextInt();
                                                         int index=v.indexOf(value);
                                                         if(index!=-1)
                                                              System.out.println("element found at index="+index);
                                                         else
                                                              System.out.println("element not found ");
                                                           break;


                      
                                             case 4:
                                                         System.out.println("Enter element for search ");
                                                         value=sc.nextInt();
                                                         b=v.contains(value);
                                                         if(b)
                                                              System.out.println("element is found");
                                                          else
                                                                System.out.println("Element is not found");
                                                           break;


 
                                             case 5:
                                                          System.out.println("Eneter value for remove");
                                                          value=sc.nextInt();
                                                          index=v.indexOf(value);
                                                          if(index!=-1)
                                                          {
                                                                 v.remove(index);
                                                          }
                                                         else 
                                                              System.out.println("Element not found");
                                                         break;


                                            case 6:
                                                         ListIterator li=v.listIterator(v.size());
                                                          while(li.hasPrevious())
                                                          {
                                                                    Object obj=li.previous();
                                                                    System.out.println(obj);
                                                          }
                                                         break;
                                       

                                              case 7:
                                                            System.exit(0);
                                                            break;


                                              default:
                                                             System.out.println("Wrong choice");
                         
                                }
                        }while(true);
           }
}