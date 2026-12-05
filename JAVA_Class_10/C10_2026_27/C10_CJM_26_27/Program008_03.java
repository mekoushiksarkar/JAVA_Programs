// Program to demonstrate the use of methods in a class

class Calculator
{
    private int result;

    Calculator()
    {
        result = 0;
    }

    void add(int a)
    {
        result = result + a;
    }

    void sub(int a)
    {
        result = result - a;
    }

    void mul(int a)
    {
        result = result * a;
    }

    void div(int a)
    {
        result = result / a;
    }

    void display()
    {
        System.out.println("Result of the calculation: " + result);
    }

    void clear()
    {
        result = 0;
    }

    public static void main(String[] args)
    {
       Calculator c = new Calculator();
        
        c.add(50);
        c.sub(10);
        c.mul(2);
        c.div(4);
        c.display();

        c.clear();
        c.display();
    }
}

// o/p

// Result of the calculation: 20
// Result of the calculation: 0
