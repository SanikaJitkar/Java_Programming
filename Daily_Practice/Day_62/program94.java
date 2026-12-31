import java.util.Scanner;
class Target
{
    public int[][] Sum(int iNo, int Arr[])
    {
        int i = 0, j = 0;
        int iCount = 0;

        int iPos[][] = new int[Arr.length * Arr.length][2];

        for(i = 0; i < Arr.length; i++)
        {
            for(j = i + 1; j < Arr.length; j++)
            {
                if(Arr[i] + Arr[j] == iNo)
                {
                    iPos[iCount][0] = i;
                    iPos[iCount][1] = j;

                    iCount++;
                }
            }
        }

        int Result[][] = new int[iCount][2];

        for(i = 0; i < iCount; i++)
        {
            Result[i][0] = iPos[i][0];
            Result[i][1] = iPos[i][1];
        }

        return Result;
    }
}

class program94
{
    public static void main(String A[])
    {
        int iTarget = 0;

        int num[] = {2, 7, 4, 3, 9, 5, 4};

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Target:");
        iTarget = scanner.nextInt();

        Target target = new Target();

        int iResult[][] = target.Sum(iTarget, num);

        if(iResult.length == 0)
        {
            System.out.println("Pair not found");
        }
        else
        {
            for(int i = 0; i < iResult.length; i++)
            {
                System.out.println("First Position: " + iResult[i][0]);
                System.out.println("Second Position: " + iResult[i][1]);
                System.out.println("-------------------");
            }
        }
    }
}