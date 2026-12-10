import java.util.Scanner;
class Number
{
    public int Min(int iNo)
    {
        int iMax = 0, iDigit = 0;

        iDigit = 0;
        iMax = iDigit ;
        while(iNo != 0)
        {
            iDigit = iNo % 10;

            if(iMax < iDigit)
            {
                iMax = iDigit;
            }

            iNo = iNo / 10;
        }

        return iMax;

    
    }
}
class program75
{
    public static void main(String A[])
    {
        int iValue = 0,iRet = 0;

        Scanner scanner = new Scanner(System.in);
        Number number = new Number();

        System.out.println("Enter Number:");
        iValue = scanner.nextInt();

        iRet =number.Min(iValue);

        System.out.println("Maximum Digit:"+iRet);

    }
}