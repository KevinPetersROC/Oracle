package productionline;

public class AudioPlayerDriver
{
    static void main(String[] args)
    {
        AudioPlayer sc1 = new AudioPlayer("Soundcore Q45", "Good Audio");
        AudioPlayer sc2 = new AudioPlayer("Soundcore Q60", "Best Audio");

        sc1.play();
        sc2.stop();

        System.out.println(sc1);
        System.out.println(sc2);
    }
}
