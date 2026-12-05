// Program to demonstrate the use of Number of Words methods in a class

class Stringopr
{
    private String s;

    Stringopr(String x)
    {
        s = x;
    }

    int len(String p)
    {
        return p.length();
    }

    int numberofwords()
    {
        int c = 0;
        for (int j = 0; j < len(s); j++)
        {
            if (s.charAt(j) == ' ')
                c++;
        }
        return (c + 1);
    }
    public static void main(String[] args)
    {
        Stringopr obj = new Stringopr("I love Java programming");
        System.out.println("Length of string: " + obj.len("I love Java programming"));
        System.out.println("Number of words: " + obj.numberofwords());
    }
}

// o/p

// Length of string: 23
// Number of words: 4
