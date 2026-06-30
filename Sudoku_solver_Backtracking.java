import java.util.*;
public class Sudoku_solver_Backtracking
{
    static char sudoku[][]= new char[9][9];

    void input()
    {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Unsolved 9*9 sudoku grid:\tEnter '_' for an empty space");
        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                sudoku[i][j]=sc.next().charAt(0);
            }
        }
        System.out.println("The Unsolved Sudoku grid:");
        print(sudoku);
    }

    static void print(char grid[][])
    {
        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                System.out.print(grid[i][j]+"\t");
            }
            System.out.println("\n");
        }

        System.out.println("\n"+"\n");
    }

    static boolean isValid(char board[][],int row,int col,int value)
    {
        char val =(char)(value+'0');
        for(int i=0;i<9;i++)
        {
            if(i!=col)
            {
                if(board[row][i]==val)
                {
                    return false;
                }
            }
        }

        for(int i=0;i<9;i++)
        {
            if(i!=row)
            {
                if(board[i][col]==val)
                {
                    return false;
                }
            }
        }

        int start_r=(row/3*3);
        int start_c=(col/3*3);
        for(int i=start_r;i<start_r+3;i++)
        {
            for(int j=start_c;j<start_c+3;j++)
            {
                if(i!=row||j!=col)
                {
                    if(board[i][j]==val)
                    {
                        return false;
                    }
                }
            }
        }

        return true;


    }

    static boolean solver(char board[][],int row,int col)
    {
        if(row==9)
        {
            return true;
        }
        int n_row=0;
        int n_col=0;
        if(col!=8)
        {
            n_row=row;
            n_col=col+1;
        }
        else
        {
            n_row=row+1;
            n_col=0;
        }

        if(board[row][col]!='_')
        {
            if(solver(board,n_row,n_col))
            {
                return true;
            }
        }
        else
        {
            for(int i=1;i<10;i++)
            {
                if(isValid(board,row,col,i))
                {
                    board[row][col]=(char)(i+'0');
                    if(solver(board,n_row,n_col))
                    {
                        return true;
                    }
                    else
                    {
                        board[row][col]='_';
                    }
                }
            }
        }
        return false;
    }

    public static void main(String args[])
    {
        Sudoku_solver_Backtracking o = new Sudoku_solver_Backtracking();
        o.input();

        if(solver(sudoku,0,0))
        {
            System.out.println("The solved sudoku grid:");
            print(sudoku);
        }
        else
        {
            System.out.println("No possible solution exists");
        }

    }
}