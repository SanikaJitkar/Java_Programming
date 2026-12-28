import java.util.*;

class program88
{
    public static void main(String A[])
    {
        //Synchronized 
        Hashtable <Integer,String> hobj = new Hashtable <Integer,String> ();

        hobj.put(11,"Amit");
        hobj.put(12,"Sagar");    //duplicate value allowed
        hobj.put(13,"Rohit");
        hobj.put(14,"Pooja");

        System.out.println(hobj);



    }
}