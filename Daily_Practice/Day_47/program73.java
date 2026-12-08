import java.util.Scanner;

class Number
{
    public int Minimum(int ptr[])
    {
        int iCnt = 0,iMin = 0;

        for(iCnt = 0, iMin = ptr[0]; iCnt <= ptr.length - 1; iCnt++)
        {
            if(ptr[iCnt] < iMin)
            {
                iMin = ptr[iCnt];
            }
        }
        return iMin;

    }
}
class program72
{
    public static void main(String A[])
    {
        int iCnt = 0, iSize = 0,iRet = 0;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Array size:");
        iSize = scanner.nextInt();

        int Arr[] = new int[iSize];

        System.out.println("Enter number:\n");
        
        for(iCnt = 0; iCnt < iSize; iCnt++)
        {
            Arr[iCnt] = scanner.nextInt();
        }

        Number number = new Number();
        iRet = number.Minimum(Arr);

        System.out.println("Maximum number:"+iRet);



    }
}