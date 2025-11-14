import java.util.*;
 class Product implements Comparable
{
         private int id;
   	private String name;
	private int price;

        Product()
       {
       }
       Product(String name,int id,int price)
       {
		this.name=name;
		this.id=id;
		this.price=price;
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
   public void setPrice(int price)
   {
             this.price=price;
    }
    public int getPrice()
    {
            return price;
    }
    public int compareTo(Object obj)
   {
           Product p=(Product)obj;
           if(this.price>p.price)
           {
                    return 1;
           }
	   else if(this.price<p.price)
	   {
			return -1;
	   }
           else
	   {
                      return 0;
           }
   }
}
public class ProductSortUsingComparableMethod
{
            public static void main(String x[])
		{
			Product p1=new Product("ABC",1,340);
			Product p2=new Product("PQR",2,40);
			Product p3=new Product("XYZ",3,740);
			Product p4=new Product("CBA",4,140);
			Product p5=new Product("BCA",5,80);

			ArrayList al=new ArrayList();
			al.add(p1);
			al.add(p2);
			al.add(p3);
			al.add(p4);
			al.add(p5);

                         System.out.println("Display product data without sorting");
			  for(Object obj:al)
        		 {
					Product p=(Product)obj;
					 System.out.println(p.getId()+"\t"+p.getName()+"\t"+p.getPrice());
 			  }
                           System.out.println("Display product data with sorting");
			  
                            Collections.sort(al);

			  for(Object obj:al)
        		 {
					Product p=(Product)obj;
					 System.out.println(p.getId()+"\t"+p.getName()+"\t"+p.getPrice());
 			  }

		}
}