import java.util.*;
class Machine
{
        private int id;
        private String name;
       
        public Machine()
        {
        }
        public Machine(String name,int id,String comp)
        {
                   this.name=name;
                   this.id=id;
                   this.comp=comp;
         }      
        public void setId(int id)
        {
                this.id=id;
        }
        public void setName(String name)
        {
                this.name=name;
        } 
        public void setComp(String name)
        {
                this.comp=comp;
        }
        public int getId()
        {
                   return id;
        }
       public String getName()
       {
                  return name;
       }
       public String getComp()
      {
                return comp;
      }
     private String comp;
}
public class MachineAppUsingArrayList
{
        public static void main(String x[])
        {
                 Machine m1=new Machine("ABC",1,"XYZ");
                 Machine m2=new Machine("PQR",2,"ABC");
                 Machine m3=new Machine("STU",3,"UTS");
                 Machine m4=new Machine("XYZ",4,"MNO");
                 Machine m5=new Machine("OPQ",5,"QOP");

                 ArrayList al=new ArrayList();
                 al.add(m1);
                 al.add(m2);
                 al.add(m3);
                 al.add(m4);
                 al.add(m5);

                 for(Object obj:al)
                 {
                           Machine m=(Machine)obj;
                           System.out.println(m.getId()+"\t"+m.getName()+"\t"+m.getComp());

                 }
         }
}