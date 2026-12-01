import java.util.Scanner;

class program344
{
    public static void main(String A[])
    {

        int iCnt = 0;
        int iSize = 0;
        int ptr[] = null;        

        Scanner scanner = null;

        scanner = new Scanner(System.in);

        System.out.println("Enter Number of Elements : ");
        iSize=scanner.nextInt();

        // Step 1 : Allocate The Memory
        ptr = new int[iSize];

        // Step 2  : use the memory
        System.out.println("Enter The Elements :");
        for(iCnt = 0; iCnt < ptr.length ; iCnt++)   
        {
            ptr[iCnt]=scanner.nextInt();
        }
       
        System.out.println("Elemets of the array are :");
        for(iCnt = 0; iCnt < ptr.length ; iCnt++)   
        {
            System.out.println(ptr[iCnt]);
        }

        // Step 3 : Deallocate the Memory
        scanner = null;
        ptr=null;

        System.gc();
    }
}