import java.util.Scanner;

class program345
{
    public static int Summation(int Arr[])
    {
        int iCnt = 0;
        int iSum = 0;

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            iSum = iSum+Arr[iCnt];
        }
        return iSum;
     }

    public static void main(String A[])
    {

        int iCnt = 0;
        int iSize = 0;
        int ptr[] = null;   
        int iRet = 0;     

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

        iRet=Summation(ptr);

        System.out.println("Summation is :"+iRet);

        // Step 3 : Deallocate the Memory
        scanner = null;
        ptr=null;

        System.gc();
    }
}