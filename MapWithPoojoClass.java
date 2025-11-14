import java.util.*;
class Player
{
    	private int id;
	private String name;
	private int run;

	Player(){
	}
	Player(int id,String name,int run)
	{
		this.id=id;
		this.name=name;
		this.run=run;
	}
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
public class MapWithPoojoClass
{
	public static void main(String x[])
	{
		LinkedHashMap<String ,ArrayList<Player>> l=new LinkedHashMap<>();
		
		Player p1=new Player(1,"Rohit",230);
		Player p2=new Player(2,"Virat",451);
		Player p3=new Player(3,"MSD",164);
      		
		ArrayList <Player> ind=new ArrayList();
		ind.add(p1);
		ind.add(p2);
		ind.add(p3);
 		
		Player p4=new Player(1,"Smith",230);
		Player p5=new Player(2,"XYZ",451);
		Player p6=new Player(3,"PQR",164);
      		
		ArrayList <Player> aus=new ArrayList();
		aus.add(p4);
		aus.add(p5);
		aus.add(p6);
		
		l.put("India",ind);
		l.put("Aus",aus);

		Set<Map.Entry<String ,ArrayList<Player>>>s=l.entrySet();
		for(Map.Entry<String,ArrayList<Player>>obj:s)
 		{
			String key=obj.getKey();
			System.out.println(key);
		
			ArrayList<Player> val=obj.getValue();
			System.out.println("---------------------------------");
			System.out.println();
			for(Player v:val)
			{
				System.out.println(v.getId()+"\t"+v.getName()+"\t"+v.getRun());
			}
			System.out.println("--------------------------------");
		}
	}
}