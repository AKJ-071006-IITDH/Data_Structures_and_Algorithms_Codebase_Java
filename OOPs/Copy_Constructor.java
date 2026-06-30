public class Copy_Constructor
{
    public static void main(String args[])
    {
        Student s1 = new Student();
        s1.name = "AAYUSH";
        s1.roll = 24004;
        s1.password = "akj@071006";
        s1.marks[0]=100;
        s1.marks[1]=90;
        s1.marks[2]=80;

        Student s2 = new Student(s1);//copy constructor
        s2.password ="ABc@345";
        for(int i=0;i<3;i++)
        {
            System.out.println(s2.marks[i]);
        }

        s1.marks[2]=60;
        for(int i=0;i<3;i++)
        {
            System.out.println(s2.marks[i]);
        }



    }    
}

class Student
{
    String name;
    int roll;
    String password;
    int marks[] = new int[3];
    Student()
    {
        System.out.println("Constructor is called...");
    }
    // Student(Student s1)//Shallow Copy Constructor
    // {
    //     this.name = s1.name;
    //     this.roll = s1.roll;
    //     this.marks = s1.marks;//the reference of the array marks[] is copied
        
    // }

    Student(Student s1)//Deep Copy Constructor
    {
        this.name = s1.name;
        this.roll = s1.roll;
        for(int i=0;i<3;i++)
        {
            this.marks[i]=s1.marks[i];
        }
    }

}
