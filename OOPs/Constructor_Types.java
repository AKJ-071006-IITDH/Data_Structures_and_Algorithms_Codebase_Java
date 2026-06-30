public class Constructor_Types
{
    public static void main(String args[])//Constructor Overloading(Polymorphism)
    {
       Student std1 = new Student();
       Student std2 = new Student("Aayush Kumar Jha");
       Student std3 = new Student(24004);
       Student std4 = new Student("Kunal",23007);
    }
}

class Student
{
    String name;
    int roll;

    Student()//Non-Parameterized Constructor
    {
        System.out.println("Constructor is called...");
    }
    Student(String name)//Parameterized Constructor
    {
        this.name = name;
    }
    Student(int roll)//Parameterized Constructor
    {
        this.roll = roll;
    }
    Student(String name, int roll)//Parameterized Constructor
    {
        this.name = name;
        this.roll = roll;
    }
}
