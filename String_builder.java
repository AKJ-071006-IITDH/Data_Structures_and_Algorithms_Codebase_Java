public class String_builder 
{
    public static void main(String args[])
    {
        StringBuilder str = new StringBuilder("Aayush");
        System.out.println(str);

        System.out.println(str.charAt(0));

        str.setCharAt(3,'j');
        System.out.println(str);

        str.insert(0,'S');
        System.out.println(str);

        str.delete(4,5);
        str.delete(0,1);
        System.out.println(str);
        str.insert(3,'u');

        str.append(" Kumar Jha");
        System.out.println(str);


    }
}
