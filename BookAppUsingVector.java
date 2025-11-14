import java.util.*;
class Book
{
        private int id;
        private String name;
        private int price;

        public int getId()
        {
              return id;
         }
        public void setId(int id)
       {
               this.id=id;
       }
       public String getName()
       {
               return name;
       }
       public void setName(String name)
       {
               this.name=name;
        }
       public int getPrice()
       {
               return price;
       }
       public void setPrice(int price)
       {
               this.price=price;
        }

}
public class BookAppUsingVector
{
          public static void main(String x[])
          {
                   Book b1=new Book("Java",1,500);
                   Book b2=new Book("Python",2,320);
                   Book b3=new Book(".Nect",3,590);
                   Book b4=new Book("C",4,230);
                   Book b5=new Book("CPP",5,400);

                   Vector v=new Vector();
                   v.add(b1);
                   v.add(b2);
                   v.add(b3);
                   v.add(b4);
                   v.add(b5);

                   for(Object obj:v)
                  {
                          Book b=(Book)obj;
                          System.out.println(b.getName()+"\t"+b.getId()+"\t"+b.getPrice());
                  }
          }          
}