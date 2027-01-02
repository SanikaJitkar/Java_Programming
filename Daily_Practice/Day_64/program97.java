import java.util.Scanner;

class Number
{
    public void Display(int ptr[])
    {
        int i = 0;

        for(i = 0; i < ptr.length; i++)
        {
            if(ptr[i] == 0)
            {
               continue;
            }

            System.out.print(ptr[i]+" ");
        }
        
    }
}

class program97
{
    public static void main (String A[])
    {
        int Arr[];
        int i = 0;
        int iValue = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter number of elements:");
        iValue = scanner.nextInt();

        Arr = new int[iValue];
        System.out.println("Enter elements:");
        for(i = 0; i < Arr.length; i++)
        {
            Arr[i] = scanner.nextInt();
        }

        Number number = new Number();

        number.Display(Arr);

    }
}