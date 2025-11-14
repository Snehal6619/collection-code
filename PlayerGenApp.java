//al =>player -> id ,name run

import java.util.*;
class Player
{
       private int id;
	private String name;
        private int run;

        public Player(){
        }
        public  Player(int id,String name,int run)
        {
              this.id=id;
	      this.name=name;
              this.run=run;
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
        public void setRun(int run)
        {
               this.run=run;
        }
        public int getRun()
        {
               return run;
        }
}
public class PlayerGenApp
{
      public static void main(String x[])
      {
    		Player p1=new Player(1,"A",204);
    		Player p2=new Player(2,"B",114);
    		Player p3=new Player(3,"C",304);
    		Player p4=new Player(4,"D",224);
    		Player p5=new Player(5,"E",194);

 		ArrayList <Player>al=new ArrayList<Player>();
                al.add(p1);
                al.add(p2);
                al.add(p3);
                al.add(p4);
                al.add(p5);

                for(Player p:al)
                {
                        System.out.println(p.getId()+"\t"+p.getName()+"\t"+p.getRun());
                }
      }
}