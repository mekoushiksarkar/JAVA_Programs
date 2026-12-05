// Program to demonstrate the use of Tollbooth methods in a class

class Tollbooth
{
    private static int ncars, amount;

    Tollbooth()
    {
        ncars = 0;
        amount = 0;
    }

    void goodcars()
    {
        ncars = ncars + 1;
        amount += 5;
    }

    void badcars()
    {
        ncars = ncars + 1;
    }

    void display()
    {
        System.out.println("Number of cars passed: " + ncars);
        System.out.println("Total amount collected: " + amount);
    }
    public static void main(String[] args)
    {
        Tollbooth t = new Tollbooth();

        t.goodcars();
        t.badcars();

        t.display();
    }
}

// o/p

// Number of cars passed: 2
// Total amount collected: 5
