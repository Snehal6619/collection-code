//al->student ->id name mark

import java.util.*;
class Student
{
       private int id;
	private String name;
        private int mark;

        public Student(){
        }
        public  Student(int id,String name,int mark)
        {
              this.id=id;
	      this.name=name;
              this.mark=mark;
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
        public void setMark(int mark)
        {
               this.mark=mark;
        }
        public int getMark()
        {
               return mark;
        }
}
public class StudentGenApp
{
      public static void main(String x[])
      {
    		Student p1=new Student (1,"A",94);
    		Student p2=new Student (2,"B",34);
    		Student p3=new Student (3,"C",54);
    		Student p4=new Student (4,"D",87);
    		Student p5=new Student (5,"E",90);

 		ArrayList <Student>al=new ArrayList<Student>();
                al.add(p1);
                al.add(p2);
                al.add(p3);
                al.add(p4);
                al.add(p5);

                for(Student p:al)
                {
                        System.out.println(p.getId()+"\t"+p.getName()+"\t"+p.getMark());
                }
      }
}