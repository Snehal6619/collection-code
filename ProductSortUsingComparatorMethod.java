import java.util.*;
 class Product 
{
         private int id;
   	private String name;
	private int price;

       /* Product()
       {
       }*/
       public Product(String name,int id,int price)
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
}
class SortByPrice  implements Comparator
{
       public int compare(Object obj1,Object obj2)
      {
           Product p1=(Product)obj1;
           Product p2=(Product)obj2;
           if(p1.getPrice()>p2.getPrice())
           {
                    return 1;
           }
	   else if(p1.getPrice()<p2.getPrice())
	   {
			return -1;
	   }
           else
	   {
                      return 0;
           }
   }
}
class SortById  implements Comparator
{
       public int compare(Object obj1,Object obj2)
      {
           Product p1=(Product)obj1;
           Product p2=(Product)obj2;
           if(p1.getId()>p2.getId())
           {
                    return 1;
           }
	   else if(p1.getId()<p2.getId())
	   {
			return -1;
	   }
           else
	   {
                      return 0;
           }
     }
}

public class ProductSortUsingComparatorMethod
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
                          
			  System.out.println("Display Product data with Price sorting");
	  
	                   SortByPrice s=new SortByPrice();
	   		    Collections.sort(al,s);


	  		  for(Object obj:al)
	 		  { 
				Product p=(Product)obj;
	    			 System.out.println(p.getId()+"\t"+p.getName()+"\t"+p.getPrice());
	 		  }
			
	  		 System.out.println("Display Product data with Id sorting");
	  
			   SortById i=new SortById();
			   Collections.sort(al,i);


	 	            for(Object obj:al)
	  		     { 
					Product p=(Product)obj;
	    				 System.out.println(p.getId()+"\t"+p.getName()+"\t"+p.getPrice());
		             }
	}

}