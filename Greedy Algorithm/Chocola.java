import java.util.*;
//You are given a chocolate bar that is in the form of an m x n grid.
//You want to break it into individual 1x1 squares.
//You can only break the chocolate horizontally or vertically,
//and each cut has a cost associated with it.

//You are given:
    //A list of horizontal cuts and their respective costs.
    
    //A list of vertical cuts and their respective costs.

//Your goal is to minimize the total cost to cut the entire chocolate
//into 1x1 pieces.

//Approach
// 1) Use all cuts --> order of cuts
// 2) after every cut --> chocolate pieces increases
// 3) Expensive cuts first , Cheap cuts afterwards
// 4) cost of vertical cut = hp * x
//    cost of horizontal cut = vp * y

public class Chocola
{
    void merge(int arr[],int start, int mid, int end)
    {
        int ind_1 =start, ind_2 = mid+1,ind_m =0;
        int merge_arr[] = new int[end-start+1];
        while(ind_1<=mid && ind_2<=end)
        {
            if(arr[ind_1]>=arr[ind_2])
            {
                merge_arr[ind_m++]= arr[ind_1++];
            }
            else
            {
                merge_arr[ind_m++] = arr[ind_2++];
            }
        }
        while(ind_1<=mid)
        {
            merge_arr[ind_m++] = arr[ind_1++];
        }
        while(ind_2<=end)
        {
            merge_arr[ind_m++] = arr[ind_2++];
        }

        for(int i=0, j= start;i<ind_m;i++,j++)
        {
            arr[j] = merge_arr[i];
        }
    }
    void merge_Sort(int arr[], int start, int end)
    {
        if(start<end)
        {
            int mid = start+((end-start)/2) ;
            merge_Sort(arr,start,mid);
            merge_Sort(arr,mid+1,end);
            merge(arr,start,mid,end);
        }
    }

    void find_Min_Cost(int horizontal_cuts_cost[], int vertical_cuts_cost[], int m , int n)
    {
        int total_cost =0;
        int hp =1, vp =1;

        int idx_h =0 , idx_v =0;
        while(idx_h < m-1 && idx_v < n-1)
        {
            if(horizontal_cuts_cost[idx_h]>vertical_cuts_cost[idx_v])
            {
                total_cost = total_cost+horizontal_cuts_cost[idx_h]*vp;
                hp++;
                idx_h++ ;
            }
            else
            {
                total_cost = total_cost+vertical_cuts_cost[idx_v]*hp;
                vp++;
                idx_v++;
            }
        }

        while(idx_h < m-1)
        {
            total_cost+= horizontal_cuts_cost[idx_h]*vp;
            hp++;
            idx_h++;
        }

        
        while(idx_v < n-1)
        {
            total_cost+= vertical_cuts_cost[idx_v]*hp;
            vp++;
            idx_v++;
        }

        System.out.println("The minimum cost to cut the chocolate into Single pieces is "+total_cost);

    }

    public static void main(String args[])
    {
        Chocola c = new Chocola();
        Scanner sc = new Scanner(System.in);

        int m ,n;
        System.out.print("Enter the number of rows in Chocolate: ");
        m = sc.nextInt();
        System.out.print("Enter the number of columns in the chocolate: ");
        n = sc.nextInt();

        int horizontal_cuts_cost[] = new int[m-1];
        int vertical_cuts_cost[] = new int[n-1];

        System.out.println("Enter the cost Of Vertical Cuts(Left to Right) in an array: ");
        for(int i=0;i<n-1;i++)
        {
            vertical_cuts_cost[i] = sc.nextInt();
        }

        System.out.println("Enter the cost Of Horizonatal Cuts(Top to Bottom) in an array: ");
        for(int i=0;i<m-1;i++)
        {
            horizontal_cuts_cost[i] = sc.nextInt();
        }
        sc.close();
        c.merge_Sort(vertical_cuts_cost,0,n-2);
        c.merge_Sort(horizontal_cuts_cost, 0, m-2);

        c.find_Min_Cost(horizontal_cuts_cost, vertical_cuts_cost, m, n);


    }
}
