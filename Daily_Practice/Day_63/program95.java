import java.util.Scanner;

class Number
{
    public int Maximum(int Arr[])
    {
        int iMax = 0;
        int i = 0;

        iMax = Arr[0];

        for(i = 0; i < Arr.length; i++)
        {
            if(iMax < Arr[i])
            {
                iMax = Arr[i];
            }
        }

        return iMax;
    }

}

class program95
{
    public static void main(String A[])
    {
        int iSize = 0;
        int Arr[];
        int i = 0, iResult = 0;

        Scanner scanner = new Scanner(System.in);
        Number number = new Number();

        System.out.println("Enter number of elements:");
        iSize = scanner.nextInt();

        Arr = new int[iSize];

        System.out.println("Enter number:");
        for(i = 0; i < iSize; i++)
        {
            Arr[i] = scanner.nextInt();
        }

        iResult = number.Maximum(Arr);

        System.out.println("Maximum number:"+iResult);

    }
}