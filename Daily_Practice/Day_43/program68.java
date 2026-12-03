import java.util.Scanner;

class Number
{
    public boolean CheckArrayPalindrome(int Arr[])
    {
        boolean bFlag = false;

        int iStart = 0, iEnd = 0;

        iStart = 0;
        iEnd = Arr.length - 1;
        bFlag = true;

        while(iStart < iEnd)
        {
            if(Arr[iStart] != Arr[iEnd])
            {
                bFlag = false;
                break;
            }
        
            iStart++;
            iEnd--;
        }
        return bFlag;

        }

}
class program68
{
    public static void main(String A[])
    {
        int ptr[] = null;
        int iSize = 0, iCnt = 0;
        boolean bRet = false;

        Scanner scanner = new Scanner(System.in);
        Number number = new Number();

        System.out.println("Enter number of elements:");
        iSize = scanner.nextInt();

        ptr = new int[iSize];

        for(iCnt = 0; iCnt < iSize; iCnt++)
        {
            ptr[iCnt] = scanner.nextInt();
        }

        bRet = number.CheckArrayPalindrome(ptr);

        if(bRet == true)
        {
            System.out.println("Palindrome Array.");
        }
        else
        {
            System.out.println(" Not Palindrome Array.");
        }

    }
}