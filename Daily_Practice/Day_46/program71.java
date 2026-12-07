import java.util.Scanner;

class Letter
{
    public void Reverse(char str[])
    {
        int i = 0 ,j = 0;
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
class program71
{
    public static void main(String A[])
    {
        char ptr[] = new char[20];

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter String:");
        ptr = scanner.nextLine().toCharArray();

        Letter letter = new Letter();
        letter.Reverse(ptr);

        System.out.println(ptr);

    }
}