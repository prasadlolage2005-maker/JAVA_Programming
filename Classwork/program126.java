import java.util.Scanner;

class Digit
{
    public int DisplayCountDigits(int iNo)
    {
        int iCount=0;
        
        //Write Updater
        if(iNo < 0)
        {
            iNo=-iNo;
        }
        while(iNo != 0)
        {
            iNo=iNo/10;                    
            iCount++;
               
        }
          return iCount;  
    }
}

class program126
{
    public static void main(String A[])
    {

      Scanner scanner =new Scanner(System.in);
      int iRet=0;
      Digit digit=new Digit();

      System.out.println("Enter Number : ");
      int iValue = scanner.nextInt();

      iRet = digit.DisplayCountDigits(iValue);

      System.out.println("Number is Digits : "+iRet);
    }    
}