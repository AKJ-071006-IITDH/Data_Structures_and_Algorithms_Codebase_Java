public class MultiLevelInheritance
{
    public static void main(String args[])
    {
        professor Veekesh = new professor();
        Veekesh.roll = "MC24BT004";
        Veekesh.study();
        Veekesh.sports = "Badminton";
        Veekesh.plays();
        Veekesh.PHD = "Maths";
        Veekesh.takesLectures(Veekesh.PHD);


    }
}

//Base Class or Parent Class
class IIT
{
    String roll;
    void study()
    {
        System.out.println(roll+"\nStudies..");
    }

    void lectures()
    {
        System.out.println("Attends Lectures...");
    }
}

//First Level Derived class
class Student extends IIT
{
    String sports;

    void plays()
    {
        System.out.println("Plays "+sports+"...");
    }
}
//Second Level Derived class
class professor extends Student
{
    String PHD;
    void takesLectures(String PHD)
    {
        System.out.println("Takes "+PHD+" Lectures...");
    }
}
