import java.util.*;
public class Mix_Mex_Max
{
    public static class Test
    {
        int a[];
        String output;

        public Test(int size)
        {
            a=new int[size];
        }
    }

    int findMex(int a , int b, int c)
    {
        
    }

    void check(Test tests[])
    {
        for(int i=0;i<tests.length;i++)
        {
            int arr_length = tests[i].a.length;
            for(int j=0;j<arr_length-2;j++)
            {
                int mex = findMex(tests[i].a[j],tests[i].a[j+1],tests[i].a[j+2]);
                int max = Math.max(tests[i].a[j],Math.max(tests[i].a[j+1],tests[i].a[j+2]));
                int min = Math.min(tests[i].a[j],Math.min(tests[i].a[j+1],tests[i].a[j+2]));
            }
        }
    }

    public static void main(String args[])
    {
        Mix_Mex_Max mmm = new Mix_Mex_Max();
        Scanner sc = new Scanner(System.in);

        int num_test_cases=sc.nextInt();
        Test tests[] =new Test[num_test_cases];

        for(int i=0;i<num_test_cases;i++)
        {
            int arr_size = sc.nextInt();
            tests[i] = new Test(arr_size);
            for(int j=0;j<arr_size;j++)
            {
                tests[i].a[j]= sc.nextInt();
            }
        }
    }
}
