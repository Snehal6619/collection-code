import java.util.*;
public class AscendingOrderApp
{
            public static void main(String x[])
            {
                     List al=new ArrayList();
                      al.add(70);
                      al.add(20);
                      al.add(50);
                      al.add(40);
                      al.add(10);

                       System.out.println("Arraylist before sort=");
                       for(Object obj:al)
                       {
                               System.out.println(obj+"\t");
                       }
                       for(int i=0;i<al.size();i++)
                       {
                                for(int j=i+1;j<al.size();j++)
                                {
                                        int prev=(int)al.get(i);
                                        int next=(int)al.get(j);
                                        if(prev>next)
                                        {
                                                al.set(i,next);
                                                al.set(j,prev);
                                        }
                                }
                       }
                       System.out.println("ArrayList after sotr=");
                       for(Object obj:al)
                       {
                               System.out.println(obj+"\t");
                       }
            }
}