public class OOPS_1
{
    public static void main(String args[])
    {
        Pen p1 = new Pen();
        p1.setColor("Blue");
        System.out.println(p1.color);
        p1.setTip(5);
        System.out.println(p1.tip);
        p1.setColor("Yellow");
        p1.setTip(8);
        System.out.println(p1.color+"\n"+p1.tip);
    }
}

class BankAccount
{
    
}
class Pen
{
    String color;
    int tip;

    void setColor(String newColor)
    {
        color = newColor;
    }

    void setTip(int newTip)
    {
        tip = newTip;
    }
}