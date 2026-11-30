package filesdemo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class FilesCopyDemo
{
    static void main(String[] args)
    {
        Path p = Paths.get("C:/JavaProgramming/gameData");
        Path p1 = Paths.get("scores");
        Path p2 = Paths.get("backup");
        Path p3 = Paths.get("Highscore");

        Path woD = p.resolve(p1);
        Path woF = p.resolve(p2);
        Path buD = p.resolve(p3);
        Path buF = p.resolve(p2.resolve(p3));

        try
        {
            if (Files.exists(woF))
                Files.createDirectories(buD);
            Files.copy(woF, buF, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.COPY_ATTRIBUTES);
            if (Files.notExists(woD))
                Files.createDirectories(woD);
            if (Files.notExists(woF))
                Files.createDirectories(woF);
        }
        catch (IOException x)
        {
            System.err.println(x);
        }
    }
}
