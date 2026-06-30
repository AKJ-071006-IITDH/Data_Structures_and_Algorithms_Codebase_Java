public class Getters_Setters
{
    public static void main(String args[])
    {
        BankAccount myAcc = new BankAccount();
        myAcc.setUsername("Aayush");
        myAcc.setpassword("akj.@071006");

        System.out.println(myAcc.getUsername()+"\n"+myAcc.getPwd());
    }
}

class BankAccount
{
    private String username ;
    private String password;

    String getUsername()
    {
        return this.username;
    }

    String getPwd()
    {
        return this.password;
    }

    void setUsername(String user)
    {
        username = user;
    }

    void setpassword(String pwd)
    {
        password = pwd;
    }
}
