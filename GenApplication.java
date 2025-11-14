import java.util.*;  
class Player{
	 private int id;
	 private String name;
	 private int run;
	 public Player(){
	 }
	 public Player(String name,int id,int run)
	 { this.name=name;
	   this.id=id;
	   this.run=run;
	 }
	 public void setId(int id)
	 { this.id=id;
	 }
	 public int getId()
	 { return id;
	 }
	 public void setName(String name)
	 { this.name=name;
	 }
	 public String getName()
	 { return name;
	 }
	 public void setRun(int run)
	 { this.run=run;
	 }
	 public int getRun()
	 { return run;
	 }
}
public class GenApplication
{
    public static void main(String x[])
	{
	   LinkedHashMap<String,ArrayList<Player>>  map = new LinkedHashMap<String,ArrayList<Player>>();


		Player p1=new Player("Rohit",1,10000);
		Player p2=new Player("Virat",2,20000);
	
	      ArrayList<Player> ind=new ArrayList<Player>();
		ind.add(p1);
		ind.add(p2);


		Player p3=new Player("Head",1,10000);
		Player p4=new Player("Smith",2,20000);
	
	      ArrayList<Player> aus=new ArrayList<Player>();
		aus.add(p3);
		aus.add(p4);
		
		
		map.put("India",ind);
		map.put("Aus",aus);
		
		Set<Map.Entry<String,ArrayList<Player>>> set = map.entrySet();
	
		for(Map.Entry<String,ArrayList<Player>> sr:set)
		{
			
			 String key=sr.getKey();
			 System.out.println("Player  list  of  "+key);
			 
			 ArrayList<Player> value=sr.getValue();
			 System.out.println("===================================");
			 System.out.println();
		
			 for(Player p:value)
			 {
				  System.out.println(p.getId()+"\t"+p.getName()+"\t"+p.getRun());
			 }
			 System.out.println("______________________________________");
		}
	
	}
}
