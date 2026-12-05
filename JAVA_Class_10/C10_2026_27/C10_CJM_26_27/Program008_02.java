// Program to demonstrate the use of methods in a class

class Sum
{
    private int x,y,z;
    private void getvalue( )
    {
        x=15;
        y=18;
    }
    void add( )
    {
        getvalue( );
        z=x+y;
    }
    void display( )
    {
        System.out.println("Sum of the numbers = "+z);
    }
    public static void main(String args[ ])
    {
        Sum ob=new Sum( );
        ob.add( );
        ob.display( );
    }
}

// o/p
// Sum of the numbers = 33
