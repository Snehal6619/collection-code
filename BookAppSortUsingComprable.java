/*Example: WAP to create POJO class name as book with field id,name and version and sort data of book using a following field case 1: id and case 2: version 


Book
Id =1 java  version =1.0
Id =2 java version =1.5
Id =3  python version=1.8
Id =4 python version =0.1*/

import java.util.*;
class Book  implements Comparable
{
          private int id;
          private String name;
	  private  double version;

          public Book(String name,int id,double version)
          {
                   this.id=id;
                   this.name=name;
		   this.version=version;
          }
          public void setId(int id)
          {
	          this.id=id;
           }
           public int getId()
           {
                     return id;
           }
          public void setName(String name)
	   {
		   this.name=name;
            }
           public String getName()
           {
                    return name;
           }
          public void setVersion(double version)
          {
                   this.version=version;
          }
          public double getVersion()
          {
                    return version;
          }
         public int compareTo(Object obj)
         {
                   Book b=(Book)obj;
                   if(this.version>b.version)
                   {
				return 1;
                   }
                  else if(this.version<b.version)
                  {
                            return -1;
                  }
                 else
                 {
                            return 0;
                 }
          }
}
public class BookAppSortUsingComprable
{
           public static void main(String x[])
          {
                    Book b1=new Book("java",1,1.0);
                    Book b2=new Book("java",2,1.5);
                    Book b3=new Book("Python",3,1.8);
                    Book b4=new Book("Python",4,0.1);
                    Book b5=new Book("C",5,0.6);

                    Vector v=new Vector();
                    v.add(b1);
                    v.add(b2);
                    v.add(b3);
                    v.add(b4);
                    v.add(b5);

                    System.out.println("Display book data without sorting");
                     for(Object obj:v)
                     {
    			    Book b=(Book)obj;
                           System.out.println(b.getId()+"\t"+b.getName()+"\t"+b.getVersion());
                    }

                     Collections.sort(v);

                     System.out.println("Display book data with sorting");
                     for(Object obj:v)
                     {
    			    Book b=(Book)obj;
                           System.out.println(b.getId()+"\t"+b.getName()+"\t"+b.getVersion());
                    }

          }
}
