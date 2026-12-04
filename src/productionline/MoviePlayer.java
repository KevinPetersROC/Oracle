package productionline;

public class MoviePlayer extends Product implements MultimediaControl
{
    public Screen screen;
    public MonitorType monitorType;

    public MoviePlayer(String name, Screen screen)
    {
        super(name);
        this.screen = screen;
    }

    public Screen getScreen()
    {
        return screen;
    }

    public MonitorType getMonitorType()
    {
        return monitorType;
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
        System.out.println("Playing next video");
    }

    @Override
    public void previous()
    {
        System.out.println("Playing previous video");
    }

    public String toString()
    {
        return super.toString() +
                "Monitor        : " + monitorType + "\n" +
                "Screen information:" + screen + "\n";
    }
}
