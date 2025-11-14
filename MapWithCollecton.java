import java.util.*;
public class MapWithCollection
{
  	public static void main(String x[])
	{
		LinkedHashMap<String,ArrayList<String>>l=new LinkedHashMap<>();
		
		ArrayList<String >ind=new ArrayList<>();
		ind.add("Rohit");
		ind.add("Virat");
		ind.add("MSD");

                ArrayList<String >aus=new ArrayList<>();
		aus.add("Smith");
		aus.add("Warnar");
		aus.add("Cummins");
		
		l.put("India",ind);
		l.put("Aus",aus);

		Set<Map.Entry<String,ArrayList<String>>>set=l.entrySet();
		for(Map.Entry<String ,ArrayList<String>> obj:set)
		{
			String key=obj.getKey();
			ArrayList<String> val=obj.getValue();
			System.out.println("Player list of ="+key);
   			for(String name:val)
			{
				System.out.println(name);
			}
		}
	}
}