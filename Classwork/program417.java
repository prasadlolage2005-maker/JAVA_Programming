class Student
{
    public int Rno;
    public String Name;
    public float Marks;
    public String City;

    public String toString()
    {
        return "Inside to string Method";
    }
}

class program417
{
    public static void main(String A[])
    {
        Student sobj = new Student();

        sobj.Rno = 11;
        sobj.Name = "Prasad";
        sobj.Marks = 99.99f;
        sobj.City = "Nagar";

        System.out.println(sobj);   // Implicit call to toString
    }
}