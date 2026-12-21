import java.util.*;

class program411
{
    public static void main(String A[])
    {
        ArrayList <Float> aobj = new ArrayList<Float>();

        aobj.add(11.21f);
        aobj.add(10.22f);
        aobj.add(11.24f);
        aobj.add(18.21f);
        aobj.add(20.40f);

        System.out.println(aobj);
        System.out.println(aobj.size());  // 5
        System.out.println(aobj.contains(11.24f));
        System.out.println(aobj.get(2));   // 51
        aobj.remove(2);

        System.out.println(aobj);
        
    }
} 


