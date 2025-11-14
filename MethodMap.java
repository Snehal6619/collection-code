import java.util.*;
public class MethodMap
{
	public static void main(String x[])
	{	
		ArrayList <Integer,String>v=new ArrayList<>();
		v.put(10,"a");
		v.put(20,"b");
		v.put(30,"c");
		v.put(40,"d");
		v.put(50,"e");

		Set<Map.Entry<Integer,String>>ent=v.entrySet();
		for(Map.Entry<Integer,String> obj:ent)
		{
			Integer i=obj.getKey();
			String s=obj.getValue();
			System.out.println(i+"\t"+s);
		}
	}
}