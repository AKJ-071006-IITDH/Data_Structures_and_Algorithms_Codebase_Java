import java.util.*;
public class A_Star_Algorithm_Grid_Ver
{
    // This custom object tracks all the coordinates , G score and F score
    public static class Node implements Comparable<Node>
    {
        int row;
        int col;
        int g;
        int f;

        public Node(int row, int col, int g, int f)
        {
            this.row = row;
            this.col = col;
            this.g = g; // Original Dijkstras score g(n) : Exact distance from start
            this.f = f; // f(n) = g(n) + h(n) ; where h(n) is a Estimated distance to the target (using the Manhattan Distance formula, which just counts blocks up/down/left/right).
        }

        @Override
        public int compareTo(Node n2)
        {
            return this.f - n2.f; // Sort by the lowest estimated Total cost
        }
    }

    // The Compass Function: Manhattan Distance Heuristic

    public int heuristic(int row, int col, int targetRow, int targetCol)
    {
        return Math.abs(row - targetRow) + Math.abs(col - targetCol);
        // return Math.sqrt(Math.pow((row-targetRow),2) + Math.pow((col-targetCol),2)); For Euclidian distance
    }

    public void aStar(int grid[][], int startRow, int startCol, int targetRow, int targetCol)
    {
        int rows = grid.length;
        int cols = grid[0].length;

        // Only need to tarck the exact distance (G scores)

        int gScore[][] = new int[rows][cols];
        for(int i=0; i<rows; i++)
        {
            for(int j=0; j<cols; j++)
            {
                gScore[i][j] = Integer.MAX_VALUE;
            }
        }

        gScore[startRow][startCol] = 0;

        PriorityQueue<Node> pq = new PriorityQueue<>();
        int startH = heuristic(startRow, startCol, targetRow, targetCol);
        pq.add(new Node(startRow, startCol, 0, startH));

        int dRow[] = {-1, 1, 0, 0};
        int dCol[] = {0, 0, -1, 1};

        while(!pq.isEmpty())
        {
            Node curr = pq.remove();

            if(curr.row == targetRow && curr.col == targetCol)
            {
                System.out.println("Target Reached !");
                System.out.println("Shortest path cost: "+ curr.g + " steps. ");
                return;
            }

            if(curr.g > gScore[curr.row][curr.col])
            {
                continue;
            }

            for(int i=0; i<4; i++)
            {
                int newRow = curr.row + dRow[i];
                int newCol = curr.col + dCol[i];

                if(newRow >=0 && newRow < rows && newCol >=0 && newCol < cols && grid[newRow][newCol] == 0)
                {
                    int tentativeG = curr.g + 1; // costs one step to move to the neighbor

                    if(tentativeG < gScore[newRow][newCol])
                    {
                        gScore[newRow][newCol] = tentativeG ;

                        int h = heuristic(newRow, newCol, targetRow, targetCol);
                        int f = tentativeG + h;

                        pq.add(new Node(newRow, newCol, tentativeG, f));
                    }
                }
            }
        }
        System.out.println("Target is completely blocked off. Unreachable!");

    }

    public static void main(String args[]) 
    {
        // A simple 5x5 Grid Map
        // 0 = Road, 1 = Wall
        // int grid[][] = {
        //     {0, 0, 0, 0, 0},
        //     {0, 1, 1, 1, 0},
        //     {0, 0, 0, 1, 0},
        //     {0, 1, 0, 0, 0},
        //     {0, 0, 0, 1, 0}
        // };

        // int grid[][] = {
        //     {0, 0, 0, 0, 0},
        //     {0, 1, 1, 1, 0},
        //     {0, 0, 0, 1, 0},
        //     {1, 1, 0, 1, 0},
        //     {0, 0, 0, 0, 0}
        // };

        int grid[][] = {
            {0, 0, 0, 0, 0},
            {0, 0, 0, 0, 0},
            {0, 0, 0, 1, 1},
            {0, 0, 0, 1, 0},
            {0, 0, 0, 1, 1}
        };

        System.out.println("Map loaded. 0 is Road, 1 is Wall.");
        System.out.println("Finding path from Top-Left (0,0) to Bottom-Right (4,4)...\n");

        A_Star_Algorithm_Grid_Ver aStarAlgorithm = new A_Star_Algorithm_Grid_Ver();
        aStarAlgorithm.aStar(grid, 0, 0, 4, 4);
    }
}
