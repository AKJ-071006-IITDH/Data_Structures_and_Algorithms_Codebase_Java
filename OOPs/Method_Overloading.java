//Multiple functions with the same name but different parameters
//Either parameter type is different or count is different
public class Method_Overloading
{
    int sum(int a , int b)
    {
        return a+b;
    }
    double sum(double a, double b)
    {
        return a+b;
    }

    public static void main(String args[])
    {
        Method_Overloading o = new Method_Overloading();
        o.sum(2,3);
        o.sum(8.7,3.9);
    }
}
