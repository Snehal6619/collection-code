import java.util.*;
class Employee
{
             private int id;
                 private String name;
                 private int sal;
 
                  public void setId(int id)
                  {
                          this.id=id;
                   }
                  public void setName(String name)
                  {
                           this.name=name;
                  }
                 public void setSal(int sal)
                 {
                          this.sal=sal;
                  }
                 public int getId()
                 {
                         return id;
                 }
                public String getName()
                {
                        return name;
                }
                public int getSal()
                {
                        return sal;
                }
}
public class EmployeeAppUsingVector
{
          public static void main(String x[])
          {
                   Employee emp1=new Employee();
                                     emp1.setId(1);
                                     emp1.setName("Sai");
                                     emp1.setSal(50000);

                     Employee emp2=new Employee();
                                     emp2.setId(2);
                                     emp2.setName("Ram");
                                     emp2.setSal(20000);

                       Employee emp3=new Employee();
                                     emp3.setId(2);
                                     emp3.setName("Suresh");
                                     emp3.setSal(40000);

                         Employee emp4=new Employee();
                                     emp4.setId(4);
                                     emp4.setName("Ramesh");
                                     emp4.setSal(30000);

                           Employee emp5=new Employee();
                                     emp5.setId(1);
                                     emp5.setName("Shyam");
                                     emp5.setSal(10000);

                           Vector v= new Vector();
                           v.add(emp1);
                           v.add(emp2);
                           v.add(emp3);
                           v.add(emp4);
                           v.add(emp5);

                          for(Object obj:v)
                          {
                                  Employee emp=(Employee) obj;
                                  System.out.println(emp.getId()+"\t"+emp.getName()+"\t"+emp.getSal());
                           }
           }
}