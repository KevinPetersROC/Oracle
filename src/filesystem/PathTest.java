package filesystem;

import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Path;

public class PathTest
{
    static void main(String[] args)
    {
        FileSystem fs = FileSystems.getDefault();
        Path p = fs.getPath("C:/JavaProgramming/NIO2/DemoFile.txt");
        System.out.println("Default Directory [" + p + "]");
    }
}
