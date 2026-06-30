import java.util.*;
public class Bit_Manipulation_GetBit 
{
    static int getBit(int num, int pos)// Finding the bit at the given position
    {
        int bitMask = 1<<pos; // 1<<pos eg: 3<<2 mean shift the bits of 3 by 2 places to its left
        if((num & bitMask)==0)
        {                                       
            return 0;
        }
        else
        {
            return 1;
        }

    }

    static void setBit(int num, int pos)// Setting the bit at the given position to 1
    {
        int bitMask = 1<<pos; // 1<<pos eg: 3<<2 mean shift the bits of 3 by 2 places to its left
        num = num | bitMask ;
        System.out.println("The new number is:"+num);
    }

    static void clearBit(int num, int pos)// Setting the bit at the given position to 0
    {
        int bitMask = 1<<pos; // 1<<pos eg: 3<<2 mean shift the bits of 3 by 2 places to its left
        num = num & (~bitMask) ;
        System.out.println("The new number is:"+num);
    }

    static void updateBit(int num, int pos)// Updating the bit at the given position to 0 if 1 and vice versa
    {
        int bitMask = 1<<pos; // 1<<pos eg: 3<<2 mean shift the bits of 3 by 2 places to its left
        if(getBit(num,pos) == 0)
        {
            num = num | bitMask ;
            System.out.println("The new number is:"+num);
        }

        else
        {
            num = num & (~bitMask) ;
            System.out.println("The new number is:"+num);
        }
    }

    @SuppressWarnings("resource")
    public static void main(String args[])
    {
        Scanner s1 = new Scanner(System.in);
        System.out.print("Enter the number:");
        int num1 = s1.nextInt();
        System.out.print("Enter the position whose bit you want to check:");
        int pos1 = s1.nextInt();
        System.out.println("The bit is:"+getBit(num1,pos1));

        System.out.print("Enter the number:");
        int num2 = s1.nextInt();
        System.out.print("Enter the position whose bit you want to change to 1:");
        int pos2 = s1.nextInt();
        setBit(num2,pos2);

        System.out.print("Enter the number:");
        int num3 = s1.nextInt();
        System.out.print("Enter the position whose bit you want to change to 0:");
        int pos3 = s1.nextInt();
        clearBit(num3,pos3);

        System.out.print("Enter the number:");
        int num4 = s1.nextInt();
        System.out.print("Enter the position whose bit you want to update:");
        int pos4 = s1.nextInt();
        updateBit(num4,pos4);

    }
}
