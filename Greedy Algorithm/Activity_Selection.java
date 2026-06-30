import java.util.*;
//sort the activities as per end time
public class Activity_Selection
{

    void max_Activities(int start[], int end[])
    {
        int activity[] = new int[100];
        int ac_count=0;
        int last_end =0;

        activity[0] =0;
        last_end = end[0];
        ac_count++;
        for(int i=1;i<end.length;i++)
        {
            if(start[i]>= last_end)
            {
                activity[ac_count] = i;
                ac_count++;
                last_end = end[i];
            }
        }

        System.out.println("The maximum number of activities that can be done is "+ac_count);
        for(int i=0;i<ac_count;i++)
        {
            System.out.print("Activity "+(activity[i]+1)+"\t");
        }

    }

    public static void main(String args[])
    {
        Activity_Selection as = new Activity_Selection();
        Scanner sc = new Scanner(System.in);
        int start[];
        int end[];
        int num;
        System.out.print("Enter the number of activities: ");
        num = sc.nextInt();
        start = new int[num];
        end = new int[num];
        System.out.println("Enter the start and end time of each activity: ");
        for(int i=0;i<num;i++)
        {
            System.out.print("Activity "+(i+1)+"\nStart Time: ");
            start[i]=sc.nextInt();
            System.out.print("End Time: ");
            end[i] = sc.nextInt();
            System.out.println();
        }
        sc.close();

        as.max_Activities(start, end);


    }
}