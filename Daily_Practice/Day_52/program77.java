import java.util.Scanner;

class Number
{
    public int SecondMax(int Arr[])
    {
        int iSMax = 0, iCnt = 0,iMax = 0;

        iMax = Arr[iCnt];

        while(iCnt < Arr.length)
        {
            if(Arr[iCnt] > iMax)
            {
                iSMax = iMax;
                iMax = Arr[iCnt];
            }
            else if((Arr[iCnt] > iSMax) && (Arr[iCnt] < iMax))
            {
                iSMax = Arr[iCnt];
            }
            iCnt++;
        }
        return iSMax;
    }
}
class program77
{
    public static void main(String A[])
    {
        int iValue = 0, iCnt = 0,iRet = 0;
        int ptr[];

        Scanner scanner = new Scanner(System.in);
        Number number = new Number();

        System.out.println("Enter number of elements:");
        iValue = scanner.nextInt();

        ptr = new int[iValue];

        System.out.println("Enter Elements:");
        for(iCnt = 0; iCnt < iValue; iCnt++)
        {
            ptr[iCnt] = scanner.nextInt();
        }

        iRet =number.SecondMax(ptr);

        System.out.println("Second Maximum Number:"+iRet);

    }
}