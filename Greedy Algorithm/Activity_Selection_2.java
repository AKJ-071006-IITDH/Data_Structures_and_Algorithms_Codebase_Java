import java.util.*;
//sort the activities as per end time
public class Activity_Selection_2
{

    void max_Activities(int activities[][] , int num)
    {
        int activity[] = new int[num];
        int ac_count=0;
        int last_end =0;

        activity[0] =activities[0][0];
        last_end = activities[0][2];
        ac_count++;
        for(int i=1;i<num;i++)
        {
            if(activities[i][1]>= last_end)
            {
                activity[ac_count] = activities[i][0];
                ac_count++;
                last_end = activities[i][2];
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
        Activity_Selection_2 as2 = new Activity_Selection_2();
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

        int activities[][] = new int[start.length][3];
        for(int i=0;i<start.length;i++)
        {
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }

        //lamba function --> shortform of Big function
        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));

        as2.max_Activities(activities,num);


    }
}