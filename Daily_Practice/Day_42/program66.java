import java.util.Scanner;
class Sentence
{
    public void Reverse(char str[])
    {
        int i = 0, j = 0;
        char cTemp = '\0';

        while(j < str.length)
        {
            j++;
        }
        j--;

        while(i < j)
        {

            cTemp = str[i];
            str[i] = str[j];
            str[j] = cTemp;

            i++;
            j--;
        }
        
    }
}
class program66
{
    public static void main(String A[])
    {
        char Arr[] = new char[20];

        Scanner scanner = new Scanner(System.in);
        Sentence sentence = new Sentence();

        System.out.println("Enter String: ");
        Arr = scanner.nextLine().toCharArray();

        sentence.Reverse(Arr);

        System.out.print(Arr);
        


    }
}