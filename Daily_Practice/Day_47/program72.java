import java.util.Scanner;

class Number
{
    public int Maximum(int ptr[])
    {
        int iCnt = 0,iMax = 0;

        for(iCnt = 0, iMax = ptr[0]; iCnt <= ptr.length - 1; iCnt++)
        {
            if(ptr[iCnt] > iMax)
            {
                iMax = ptr[iCnt];
            }
        }
        return iMax;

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
        iRet = number.Maximum(Arr);

        System.out.println("Maximum number:"+iRet);



    }
}