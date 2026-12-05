// Program to demonstrate the use of Array methods in a class

import java.util.*;

class Array
{
    private int a[] = new int[10];
    private int b[] = new int[10];

    public void getlist()
    {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter 5 elements for array a: ");
        for (int i = 0; i < 5; i++)
        {
            a[i] = in.nextInt();
        }
        System.out.println("Enter 5 elements for array b: ");
        for (int j = 0; j < 5; j++)
        {            
            b[j] = in.nextInt();
        }
    }

    int sum(int x, int y)
    {
        return x + y;
    }

    int max(int x, int y)
    {
        return (x > y) ? x : y;
    }

    void display()
    {
        for (int j = 0; j < 5; j++)
        {
            System.out.println("Sum of corresponding numbers: " + sum(a[j], b[j]));
            System.out.println("Maximum of corresponding numbers: " + max(a[j], b[j]));
        }
    }
    public static void main(String[] args)
    {
        Array obj = new Array();
        obj.getlist();
        obj.display();
    }
}

// o/p

// Enter 5 elements for array a: 
// 1
// 2
// 3
// 4
// 5
// Enter 5 elements for array b: 
// 10
// 20
// 30
// 40
// 50
// Sum of corresponding numbers: 11
// Maximum of corresponding numbers: 10
// Sum of corresponding numbers: 22
// Maximum of corresponding numbers: 20
// Sum of corresponding numbers: 33
// Maximum of corresponding numbers: 30
// Sum of corresponding numbers: 44
// Maximum of corresponding numbers: 40
// Sum of corresponding numbers: 55
// Maximum of corresponding numbers: 50
