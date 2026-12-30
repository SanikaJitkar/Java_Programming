import java.util.Scanner;

class StudentData
{
    String name;
    int rno;
    int marks[] = new int[3];

    StudentData(String name, int rno, int marks[])
    {
        
        this.name = name;
        this.rno = rno;
        this.marks = marks;

    }

    public int TotalMarks(int Marks[])
    {
        int Total = 0, i = 0;
        Total = 0;
        for(i = 0; i < Marks.length; i++)
        {
            Total = Total + Marks[i];
        }
        return Total;
    }

    public float Percentage(int Total)
    {
        float fPer = 0.0f;
        final float TotalMarks = 300.0f;

        fPer = (Total / TotalMarks) * 100;

        return fPer;
    }

    public void Grade(float fPer)
    {
        if(fPer > 95)
        {
            System.out.println("A+");
        }
        else
        {
            System.out.println("A");
        }
    }
    
}
class program93
{
    public static void main(String A[])
    {
        int RNo = 0, i = 0, iResult = 0;
        float fResult = 0.0f;
        String Name;
        int Marks[] = new int[3];

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Student Name:");
        Name = scanner.nextLine();

        System.out.println("Enter Roll No.:");
        RNo = scanner.nextInt();

        System.out.println("Enter three subject Marks:");
        for(i = 0; i < Marks.length; i++)
        {
            Marks[i] = scanner.nextInt();
        }

        StudentData studentdata = new StudentData(Name, RNo, Marks);

        iResult = studentdata.TotalMarks(Marks);

        System.out.println("TotalMarks:"+iResult);

        fResult = studentdata.Percentage(iResult);

        System.out.println("Percentage:"+fResult);

        studentdata.Grade(fResult);

    }
}

