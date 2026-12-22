class Student
{
    public Student(int A,String B,float C,String D)
    {
        this.Rno = A;
        this.Name = B;
        this.Marks = C;
        this.City = D;
    }

    public int Rno;
    public String Name;
    public float Marks;
    public String City; 

    @Override 
    public String toString()
    {
        return Rno+" | "+Name+" | "+Marks+" | "+City;
    }
}

class program419
{
    public static void main(String A[])
    {
        Student sobj1 = new Student(11,"Prasad",99.99f,"Pune");
        Student sobj2 = new Student(12,"Pooja",88.86f,"Nagar");
        Student sobj3 = new Student(13,"rahul",90.66f,"Satara");
        Student sobj4 = new Student(14,"Sagar",98.26f,"Kokan");


        System.out.println(sobj1); 
        System.out.println(sobj2);
        System.out.println(sobj3);
        System.out.println(sobj4);
          // Implicit call to toString
    }
}