import java.util.Scanner;
class Letter
{

    public int Small(char str[])
    {
        char ch = '\0';
        int iCnt = 0, iCount = 0;

        iCount = 0;
        while(iCnt < str.length)
        {
            if((str[iCnt] >= 'a') && (str[iCnt] <= 'z'))
            {
                iCount++;
            }
            iCnt++;

        }
        return iCount;

    }
}
class program76
{
    public static void main(String A[])
    {
        char Arr[] = new char[20];
        int iRet = 0;

        Scanner scanner = new Scanner(System.in);
        Letter letter = new Letter();

        System.out.println("Enter string:");
        Arr = scanner.nextLine().toCharArray();

        iRet =letter.Small(Arr);

        System.out.println("Count of small letter:"+iRet);

        

    }
}