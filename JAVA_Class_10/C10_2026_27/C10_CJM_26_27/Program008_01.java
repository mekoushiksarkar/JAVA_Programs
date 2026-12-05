// Program to demonstrate the use of methods in a class

class Sum
{
    private int x,y,z;
    void getvalue( )
    {
        x=5;
        y=18;
    }
    void add( )
    {
        z=x+y;
    }
    void display( )
    {
        System.out.println("Sum of the numbers = "+z);
    }
    public static void main(String args[ ])
    {
        Sum ob=new Sum( );
        ob.getvalue( );
        ob.add( );
        ob.display( );
    }
}

// o/p
// Sum of the numbers = 23