import java.util.*;

class Student
{
    public int Rno;
    public String Name;
    public float Marks;
    public String City; 
    
    public Student(int A,String B,float C,String D)
    {
        this.Rno = A;
        this.Name = B;
        this.Marks = C;
        this.City = D;
    }

    @Override 
    public String toString()
    {
        return Rno+" | "+Name+" | "+Marks+" | "+City;
    }
}

class program422
{
    public static void main(String A[])
    {
        ArrayList <Student> Lobj = new ArrayList<Student>();

        Student sobj1 = new Student(11,"Prasad",99.99f,"Pune");
        Student sobj2 = new Student(12,"Pooja",88.86f,"Nagar");
        Student sobj3 = new Student(13,"rahul",90.66f,"Satara");
        Student sobj4 = new Student(14,"Sagar",98.26f,"Kokan");

        Lobj.add(sobj1);
        Lobj.add(sobj2);
        Lobj.add(sobj3);
        Lobj.add(sobj4);

        Iterator iobj = Lobj.iterator();

        while(iobj.hasNext())
        {
            System.out.println(iobj.next());
        }

        Lobj.clear();
    }
}