import java.util.*;
public class N_queens_Backtracking
{
   static int n;
   static char chess_board[][];
   
   void input()
   {
     @SuppressWarnings("resource")
    Scanner s1 = new Scanner(System.in);
     System.out.print("Enter the value of n to create a chessboard of size (n*n) with n Queens: ");
     n =s1.nextInt();
     chess_board = new char[n][n];

     for(int i=0;i<n;i++)
     {
        for(int j=0;j<n;j++)
        {
            chess_board[i][j]='_';
        }
     }

   }

   void print(char arr[][])
   {
    for(int i=0;i<n;i++)
    {
       for(int j=0;j<n;j++)
       {
           System.out.print(arr[i][j]+"\t");
       }
       System.out.println("\n");
    }
    System.out.println("\n"+"\n"+"\n");
   }

   boolean isSafe(char chess[][],int row,int col)
   {
      for(int j=0;j<n;j++)//horizontal
      {
         if(chess[row][j]=='Q')
         {
            return false;
         }
      }

      for(int i=0;i<n;i++)//vertical
      {
         if(chess[i][col]=='Q')
         {
            return false;
         }
      }

      for(int i=row,j=col;i>=0&&j>=0;i--,j--)//upper left
      {
         if(chess[i][j]=='Q')
         {
            return false;
         }
      }

      for(int i=row,j=col;i<n&&j<n;i++,j++)//bottom right
      {
         if(chess[i][j]=='Q')
         {
            return false;
         }
      }

      for(int i=row,j=col;i>=0&&j<n;i--,j++)//upper right
      {
         if(chess[i][j]=='Q')
         {
            return false;
         }
      }

      for(int i=row,j=col;i<n&&j>=0;i++,j--)//bottom left
      {
         if(chess[i][j]=='Q')
         {
            return false;
         }
      }

      return true;
   }
   void arrange(char chess[][],int col)
   {
      if(col==n)
      {
         print(chess);
         return;
      }
      for(int row=0;row<n;row++)
      {
        if(isSafe(chess,row,col)==true)
        {
            chess[row][col]='Q';
            arrange(chess,col+1);
            chess[row][col]='_';
        }
      }
   }

   public static void main(String args[])
   {
      N_queens_Backtracking o = new N_queens_Backtracking();
      o.input();
      o.arrange(chess_board,0);

   }
}
