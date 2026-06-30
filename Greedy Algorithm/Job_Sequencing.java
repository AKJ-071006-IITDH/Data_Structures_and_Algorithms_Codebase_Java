import java.util.*;

public class Job_Sequencing
{

    void job_sequence(int jobs[][], int num)
{
    // Step 1: Find max deadline
    int maxDeadline = 0;
    for (int i = 0; i < num; i++)
    {
        if (jobs[i][1] > maxDeadline)
        {
            maxDeadline = jobs[i][1];
        }
    }

    // Step 2: Track used time slots
    boolean[] slot = new boolean[maxDeadline + 1]; // 1-based indexing
    int[] job = new int[maxDeadline + 1]; // store job IDs (index 1 to maxDeadline)
    int profit = 0;

    // Step 3: Traverse in reverse (descending profit order)
    for (int i = num - 1; i >= 0; i--)
    {
        int deadline = jobs[i][1];
        // Find latest available slot before or on deadline
        for (int j = deadline; j > 0; j--)
        {
            if (!slot[j])
            {
                slot[j] = true;
                job[j] = jobs[i][0];
                profit += jobs[i][2];
                break;
            }
        }
    }

    // Step 4: Print results
    System.out.println("Sequence of Jobs: ");
    for (int i = 1; i <= maxDeadline; i++)
    {
        if (slot[i])
         {
            System.out.print("Job " + (job[i] + 1) + "\t");
         }
    }
    System.out.println("\nThe total profit = " + profit);
}


    public static void main(String args[])
    {
        Job_Sequencing js = new Job_Sequencing();
        Scanner sc = new Scanner(System.in);

        int num;
        System.out.print("Enter the number of jobs: ");
        num = sc.nextInt();
        int job_deadline[] = new int[num];
        int job_profit[] = new int[num];

        for(int i=0;i<num;i++)
        {
            System.out.print("Job "+(i+1)+":\n");
            System.out.print("Deadline: ");
            job_deadline[i] =sc.nextInt();
            System.out.print("Profit: ");
            job_profit[i] = sc.nextInt();
            System.out.println();
        }
        sc.close();

        int jobs[][] = new int[num][3];

        for(int i=0;i<num;i++)
        {
            jobs[i][0] =i;
            jobs[i][1] =job_deadline[i];
            jobs[i][2] = job_profit[i];
        }

        Arrays.sort(jobs, Comparator.comparingDouble(o -> o[2]));

        js.job_sequence(jobs, num);
        
    }
}
