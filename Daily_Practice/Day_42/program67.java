import java.util.Scanner;
class Number
{

    public void DigitSum(int str[])
    {
        int iCnt = 0, iDigit = 0, iSum = 0;

        for(iCnt = 0; iCnt < str.length; iCnt++)
        {
            iSum = 0;
            while(str[iCnt] != 0)
            {
                iDigit = str[iCnt] % 10;
                
                iSum = iSum + iDigit;

                str[iCnt] = str[iCnt] / 10;
            }
            System.out.print(iSum+"\t"); 
        }  
        
    }
}
class program67
{
    public static void main(String A[])
    {
        int ptr[] = null;
        int iCnt = 0, iSize = 0;

        Scanner scanner = new Scanner(System.in);
        Number number = new Number();

        System.out.println("Enter number of elements:");
        iSize = scanner.nextInt();

        ptr = new int[iSize];

        System.out.println("Enter number:");

        for(iCnt = 0; iCnt < ptr.length; iCnt++)
        {
            ptr[iCnt] = scanner.nextInt();
        }

        number.DigitSum(ptr);

    }
}