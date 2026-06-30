// public class Fibonacci Time Complexity: O(2^n)
// {
//     static int fibo(int n)
//     {
//         if(n==1)
//         {
//             return 0;
//         }
//         if(n==2)
//         {
//             return 1;
//         }
//         return (fibo(n-1)+fibo(n-2));

//     }
//     public static void main(String args[])
//     {
//         int n =10;
//         int fib = fibo(n);
//         System.out.println(fib);
//     }


// }

// public class Fibonacci //Memoization(Top Down) : Dynamic Programming using Recursion
// {
//     static long fibo(int n , long f[]) // O(n)
//     {
//         if(n==1)
//         {
//             return 0;
//         }
//         if(n==2)
//         {
//             return 1;
//         }
        
//         if(f[n]!=-1)
//         {
//             return f[n];
//         }

//         f[n]= fibo(n-1,f)+fibo(n-2,f);
//         return f[n];
//     }
//     public static void main(String args[])
//     {
//         int n = 50;
//         long f[]= new long[n+1];
//         for(int i=0;i<n+1;i++)
//         {
//             f[i] = -1;
//         }

//         System.out.println(fibo(n,f));
//     }
// }

public class Fibonacci // Tabulation(Bottom Up) : Dynamic programming using Iteration
{
    public static void main(String args[])
    {
        int n = 10;
        long dp[] = new long[n+1];

        dp[1]=0;
        dp[2]=1;

        for(int i=3;i<=n;i++)
        {
            dp[i] = dp[i-1]+dp[i-2];
        }

        System.out.println(dp[n]);
    }
}



