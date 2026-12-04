package productionline;

public class AudioPlayer extends Product implements MultimediaControl
{
    public String audioSpecification;
    ItemType mediaType;

    public AudioPlayer(String name, String audioSpecification)
    {
        super(name);
        this.audioSpecification = audioSpecification;
        mediaType = ItemType.AudioMobile;
    }

    @Override
    public void play()
    {
        System.out.println("Playing");
    }

    @Override
    public void stop()
    {
        System.out.println("Stopping");
    }

    @Override
    public void next()
    {
        System.out.println("Going to the next song");
    }

    @Override
    public void previous()
    {
        System.out.println("Going to the previous song");
    }

    public String toString()
    {
        return super.toString() +
                "Audio Spec     : " + audioSpecification + "\n" +
                "Type           : " + mediaType + "\n";
     }
}
