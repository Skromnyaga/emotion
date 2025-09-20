package pages.analyzeNow;

class A
{
    public void print()
    {
        System.out.println("A.print() is called");
    }
}

class B extends A
{
    public void print()
    {
        System.out.println("B.print() is called");
    }
}

public class Main
{
    public static void main(String[] args)
    {
        A call = new B();
        call.print();
    }
}