package productionline;

public class MoviePlayerDriver
{
    static void main(String[] args)
    {
        MoviePlayer player1 = new MoviePlayer("MoviePlayer1", new Screen("600x400",60,10));
        MoviePlayer player2 = new MoviePlayer("MoviePlayer2", new Screen("600x400", 60, 35));

        System.out.println(player1);
        System.out.println(player2);
    }
}
