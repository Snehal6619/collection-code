//1 WAP to create Player class with field id,name and run and store 5 players object in Vector and display it

import java.util.*;
 class Player
{
        private int id;
        private String name;
        private int run;
       
        public void setId(int id)
        {
                 this.id=id;
        }
        public void setName(String name)
        {
                 this.name=name;
        }
        public void setRun(int run)
        {
                 this.run=run;
        }
       public int getId()
       {
              return id;
       }
       public String getName()
       {
                return name;
       }
      public int getRun()
      {
              return run;
      }
}
public class VectorUserObjApp
{
           public static void main(String x[])
           {
                     Player p1=new Player();
                                p1.setId(1);
                                p1.setName("ABC");
                                p1.setRun(100);

                       Player p2=new Player();
                                p2.setId(2);
                                p2.setName("PQR");
                                p2.setRun(110);

                         Player p3=new Player();
                                p3.setId(3);
                                p3.setName("XYZ");
                                p3.setRun(164);

                          Player p4=new Player();
                                p4.setId(4);
                                p4.setName("STV");
                                p4.setRun(89);

                            Player p5=new Player();
                                p5.setId(5);
                                p5.setName("OPQ");
                                p5.setRun(190);

                           Vector v= new Vector();
                            v.add(p1);
                            v.add(p2);
                            v.add(p3);
                            v.add(p4);
                            v.add(p5);
                       
                           for(Object obj:v)
                           {
                                   Player p=(Player)obj;
                                   System.out.println(p.getId()+"\t"+p.getName()+"\t"+p.getRun());
                           }
           }
}