public class Constructor
{
    public static void main(String args[])
    {
        Student std1 = new Student("Aayush Kumar Jha", "MC24BT004");
        System.out.println(std1.name+"\n"+std1.roll);
    }
}

class Student
{
    String name;
    String roll;

    Student(String name, String roll)
    {
        this.name = name;
        this.roll = roll;
    }
}
