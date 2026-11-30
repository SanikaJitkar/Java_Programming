import java.util.Scanner;
class Number
{
    public boolean Check(int Arr[],int iNo)
    {
        int iCnt = 0;

        for(iCnt = 0; iCnt <= Arr.length - 1; iCnt++)
        {
            if(Arr[iCnt] == iNo)
            {
                return true;
            }
        }
        return false;
    }

}
class program65
{
    public static void main(String A[])
    {
        int iCnt = 0, iSize = 0,iValue = 0;
        int ptr[] = null;
        boolean bRet = false;

        Scanner scanner = new Scanner(System.in);
        Number number = new Number();

        System.out.println("Enter number of elements:");
        iSize = scanner.nextInt();

        ptr = new int [iSize];

        System.out.println("Enter element:");

        for(iCnt = 0; iCnt <= iSize - 1; iCnt++)
        {
            ptr[iCnt] = scanner.nextInt();
        }

        System.out.println("Ente number:");
        iValue = scanner.nextInt();

        bRet = number.Check(ptr,iValue);

        if(bRet == true)
        {
            System.out.println("Number is present.");
        }
        else
        {
            System.out.println("Number is absent.");
        }

    }
}