public class Static
{
    public static void main(String args[])
    {
        Student s1 = new Student();
        s1.schoolName = "Banaras Hindu University";

        Student s2 = new Student();
        System.out.println(s2.schoolName);
        
    }
}
// Any changes done to the (static)schoolName field of Student
//class using any of its object will reflect in all other 
//objects of that class
class Student
{
    String name ;
    int roll;

    static String schoolName;

    void setName(String name)
    {
        this.name = name;
    }
    String getName()
    {
        return this.name;
    }
}
