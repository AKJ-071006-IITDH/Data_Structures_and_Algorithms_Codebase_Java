public class Access_Specifiers
{
    public static void main(String args[])
    {
        BankAccount o1 = new BankAccount();
        o1.username = "Aayush";
        // o1.password = "!@#*";The field BankAccount.password is not visible
        o1.setPassword("!GY%$");
        //The field password cannnot be accessed outside the class where it is declared
    }
}

class BankAccount
{
    public String username;
    private String password;
    public void setPassword(String pwd)
    {
        password = pwd;
    }
}
