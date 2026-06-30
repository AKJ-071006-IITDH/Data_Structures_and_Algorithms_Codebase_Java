import java.util.*;
public class Total_paths_maze
{
    static int n,m;
    int maze[][];

    void input()
    {
        @SuppressWarnings("resource")
        Scanner s1 = new Scanner(System.in);
        System.out.println("Enter the rows and columns in the maze: ");
        n=s1.nextInt();
        m=s1.nextInt();
        maze =new int [n][m];
    }

    static int path_finder(int row ,int col)
    {
        if(row==n-1||col==m-1)
        {
            return 1;
        }

        int down = path_finder(row+1,col);

        int right= path_finder(row,col+1);

        return down+right;

        
    }

    public static void main(String args[])
    {
        Total_paths_maze o = new Total_paths_maze();
        o.input();

       int count= path_finder(0,0);
       System.out.println("The number of possible ways to reach ("+n+","+m+") is "+count);

    }
}
