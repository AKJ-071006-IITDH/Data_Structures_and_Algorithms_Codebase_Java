import java.util.*;

class Item
{
    double weight, value, ratio;

    Item(double weight, double value)
    {
        this.weight = weight;
        this.value = value;
        this.ratio = value / weight;
    }
}

public class Fractional_Knapsack_2
{

    void fillKnapsack_2(Item[] items, double capacity)
    {
        Arrays.sort(items, (a, b) -> Double.compare(b.ratio, a.ratio));

        double currWeight = 0, currValue = 0;

        for (Item item : items)
        {
            if (currWeight >= capacity)
            {
                break;
            }
            double remaining = capacity - currWeight;

            if (item.weight <= remaining)
            {
                currWeight += item.weight;
                currValue += item.value;
            }
            else
            {
                currValue += item.ratio * remaining;
                currWeight = capacity;
            }
        }

        System.out.println("The maximum value of fully filled knapsack is: " + currValue);
    }

    public static void main(String[] args)
    {
        Fractional_Knapsack_2 fk2 = new Fractional_Knapsack_2();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of Items: ");
        int n = sc.nextInt();

        if (n <= 0)
        {
            System.out.println("No items to process.");
            sc.close();
            return;
        }

        Item[] items = new Item[n];
        for (int i = 0; i < n; i++)
        {
            System.out.println("Item " + (i + 1) + ":");
            System.out.print("Weight (in kg): ");
            double w = sc.nextDouble();
            System.out.print("Value (in Rupees): ");
            double v = sc.nextDouble();
            items[i] = new Item(w, v);
        }

        System.out.print("Enter the weight capacity of the Knapsack: ");
        double cap = sc.nextDouble();
        sc.close();

        fk2.fillKnapsack_2(items, cap);
    }
}
