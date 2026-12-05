// Program to demonstrate the use of Commission methods in a class

class Salecom
{
    private double sale, com;

    Salecom(double s, double c)
    {
        sale = s;
        com = c;
    }

    void commission()
    {
        if (sale <= 1000)
            com = 5.0 / 100.0 * sale;
        if (sale > 1000 && sale <= 2000)
            com = 10.0 / 100.0 * sale;
        if (sale > 2000)
            com = 15.0 / 100.0 * sale;
    }

    void display()
    {
        System.out.println("Sale value: " + sale);
        System.out.println("Commission to the salesman: " + com);
    }
    public static void main(String[] args)
    {
        Salecom s1 = new Salecom(800, 0);
        s1.commission();
        s1.display();

        Salecom s2 = new Salecom(1500, 0);
        s2.commission();
        s2.display();

        Salecom s3 = new Salecom(2500, 0);
        s3.commission();
        s3.display();
    }
}

// o/p

// Sale value: 800.0
// Commission to the salesman: 40.0
// Sale value: 1500.0
// Commission to the salesman: 150.0
// Sale value: 2500.0
// Commission to the salesman: 375.0
