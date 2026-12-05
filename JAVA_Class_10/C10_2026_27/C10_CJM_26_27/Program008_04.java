// Program to demonstrate the use of Palindrome methods in a class

class Number
{
    private int num;

    Number(int x)
    {
        num = x;
    }

    int reverse(int n)
    {
        int rev = 0, r;
        while (n != 0)
        {
            r = n % 10;
            rev = rev * 10 + r;
            n = n / 10;
        }
        return rev;
    }

    void palindrome()
    {
        int k = reverse(num);
        if (k == num)
            System.out.println("Number is palindrome");
        else
            System.out.println("Number is not palindrome");
    }
    public static void main(String[] args)
    {
        Number n1 = new Number(121);
        n1.palindrome();

        Number n2 = new Number(123);
        n2.palindrome();
    }
}

// o/p

// Number is palindrome
// Number is not palindrome
