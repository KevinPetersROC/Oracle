package productionline;

public class PlayerDriver
{
    static void main(String[] args)
    {
        MultimediaControl mc1 = new AudioPlayer("Soundcore q45", "Good Audio");
        MultimediaControl mc2 = new MoviePlayer("MoviePlayer", new Screen("1920x1080",144,1));

        mc1.play();
        mc2.previous();
    }
}
