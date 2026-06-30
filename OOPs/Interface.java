public class Interface
{
    public static void main(String args[])
    {
        Queen q = new Queen();
        q.moves();
    }
}

interface Herbivore
{

}

interface Carnivore
{

}

class Bear implements Herbivore, Carnivore// multiple inheritance
{

}

interface ChessPlayer
{
    void moves();
}

class Queen implements ChessPlayer
{
    public void moves()
    {
        System.out.println("up , down , left , right , diagonal all four directions");
    }
}

class Rook implements ChessPlayer
{
    public void moves()
    {
        System.out.println("up. down , left , right");
    }
}

class King implements ChessPlayer
{
    public void moves()
    {
        System.out.println("up , down , left , right, diagonal all 4 directions by 1 step");
    }
}
