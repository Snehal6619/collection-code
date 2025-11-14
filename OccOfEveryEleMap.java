import java.util.*;
public class OccOfEveryEleMap
{
	public static void main(String x[])
	{
         	int a[]=new int[10];
		Scanner sc = new Scanner(System.in);
		System.out.println("Eneter element");
		for(int i=0;i<a.length;i++)
		{
			a[i]=sc.nextInt();
		}
		LinkedHashMap<Integer,Integer> map=new LinkedHashMap<Integer,Integer>();
		for(int val:a)
		{
				Integer count=map.get(val);
				if(count==null)
				{
					count=0;
				}
				count++;
				map.put(val,count);
		}
		System.out.println("Find occurence value");
		Set<Map.Entry<Integer,Integer>> set =map.entrySet();
		for(Map.Entry m:set)
		{ 
			System.out.println(m.getKey()+"\t"+m.getValue());
		}

	}
}