import java.util.*;
public class cricket
{
    int it ,r,s1,r1,s2,s3,s4,r2,r3,t,t1;
    static int inp;
    
    cricket()
    {
        it =0; inp =0; s1 =0; r=0; r1=0 ; s2=0; s3=0; s4=0; r2=0;r3=0; t=0; t1 =0;
    }
    
    void toss()
    {
        @SuppressWarnings("resource")
        Scanner o1 = new Scanner(System.in);
        System.out.println("LET'S PLAY\nPRESS 1 OR 2 FOR TOSS");
        t = (int)(Math.random()*2+1);
        it = o1.nextInt();
        if(it == t)
        {
            System.out.println("YOU WON THE TOSS\nPRESS 1 TO BAT AND 2 TO BOWL ");
            
            inp = o1.nextInt();
            }
        else
        {
            System.out.println("COMPUTER WON THE TOSS");
            t1 = (int)(Math.random()*2+1);
            if(t1 ==1)
            {
                System.out.println("COMPUTER CHOSE TO BAT\n ENTER THE RUNS");
                cric2();
            }
            else
            {
                System.out.println("COMPUTER CHOSE TO BOWL\n ENTER YOUR RUNS");
                cric1();
            }
        }
    }
    
    void cric1()
    { 
    @SuppressWarnings("resource")
    Scanner o2 = new Scanner(System.in);
        System.out.println("NOW YOU WILL BAT\nENTER YOUR RUNS");
        for(int i =0; i<100 ; i++)
        {
            r = o2.nextInt();
            int t3 = (int)(Math.random()*10 +1);
            if(r == t3)
            {
                System.out.println("YOU ARE OUT\nYOUR SCORE IS "+s1+"\nNOW COMPUTER WILL BAT");
                break;
            }
            else
            {
                s1 = s1+r;
                System.out.println("YOUR SCORE IS "+s1);
            }
        }
        
            for(int i =0; i<100 ; i++)
        {
            r1 = o2.nextInt();
            int t4 = (int)(Math.random()*10 +1);
            if(r1 == t4)
            {
                System.out.println("COMPUTER IS  OUT");
                if(s1> s2)
                {
                    System.out.println("YOU WIN");
                    break;
                }
                else
                {
                    System.out.println("COMPUTER WIN");
                    break;
                }
                
            }
            else
            {
                s2 = s2+t4;
                if(s2>s1)
                {
                    System.out.println("COMPUTER SCORE IS "+s2);
                    System.out.println("COMPUTER WINS");
                    System.exit(0);
                }
                System.out.println("COMPUTER SCORE IS "+s2);
                
            }
        }
        
        
    }
    
    void cric2()
    {
        @SuppressWarnings("resource")
        Scanner o3 = new Scanner(System.in);
        System.out.println("NOW COMPUTER WILL BAT\nENTER YOUR RUNS");
        for(int i =0; i<100 ; i++)
        {
            r2 = o3.nextInt();
            int t5= (int)(Math.random()*10 +1);
            if(r2 == t5)
            {
                System.out.println("COMPUTER IS OUT\nCOMPUTER SCORE IS "+s3+"\nNOW YOU WILL BAT");
                break;
            }
            else
            {
                s3 = s3+t5;
                System.out.println("COMPUTER SCORE IS "+s3);
            }
        }
        
            for(int i =0; i<100 ; i++)
        {
            r3 = o3.nextInt();
            int t6 = (int)(Math.random()*10 +1);
            if(r3 == t6)
            {
                System.out.println("YOU ARE OUT");
                if(s3<s4)
                {
                    System.out.println("YOU WIN");
                    break;
                }
                else
                {
                    System.out.println("COMPUTER WIN");
                    break;
                }
                
            }
            else
            {
                s4= s4+r3;
                if(s4>s3)
                {
                    System.out.println("YOUR SCORE IS "+s4);
                    System.out.println("YOU WIN");
                    System.exit(0);
                }
                System.out.println("YOUR SCORE IS "+s4);
                
            }
        }
        
    }
    
    
    public static void main(String args[])
    {
        cricket ob = new cricket();
        ob.toss();
        if(inp ==1)
        {
        ob.cric1();
        }
        else
        {
        ob.cric2();
        }
    }
}
