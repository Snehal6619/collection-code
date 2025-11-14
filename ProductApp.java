//4 WAP to create class name as Product with id,name and price and find the product list whose price is same and display it

import java.util.*;
 class  Product
{
        private int id;
        private String name;
        private double price;
  
       public Product()
       {
       }
       public Product(String name,int id,double price)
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
       public void setPrice(double price)
       {
                 this.price=price;
       }
       public double getPrice()
       {
                return price;
       }
}
public class ProductApp
{     
      public static void main(String x[])
      {
         Product p1 = new Product ("ABC",1,100);
         Product p2 = new Product ("PQR",2,200);
         Product p3 = new Product ("XYZ",3,300);
         Product p4 = new Product ("OPQ",4,400);
         Product p5 = new Product ("STU",5,500);
    
         Vector v =  new Vector();
                   v.add(p1);
                   v.add(p2);
                    v.add(p3);
                    v.add(p4);
                    v.add(p5);

            for(Object obj:v)
            {
                      Product p=(Product)obj;
                      System.out.println(p.getId()+"\t"+p.getName()+"\t"+p.getPrice());
            }
      }
}