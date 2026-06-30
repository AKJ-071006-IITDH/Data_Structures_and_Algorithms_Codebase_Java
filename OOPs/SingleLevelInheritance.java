public class SingleLevelInheritance
{
    public static void main(String args[])
    {
        Student Aayush = new Student();
        Aayush.roll = "MC24BT004";
        Aayush.study();
        Aayush.lectures();
        Aayush.sports = "Badminton";
        Aayush.plays();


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

//Derived class
class Student extends IIT
{
    String sports;

    void plays()
    {
        System.out.println("Plays "+sports+"...");
    }
}
