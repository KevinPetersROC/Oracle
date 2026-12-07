package productionline;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

public class ProcessFiles
{
    private Path p;
    private Path p2;
    private Path p3;

    public ProcessFiles()
    {
        p = Paths.get("C:/LineTests");
        p2 = Paths.get("TestResults.txt");
        p3 = p.resolve(p2);
        createDirectory();
    }

    private void createDirectory()
    {

    }

    public void writeFile(EmployeeInfo emp) throws IOException
    {

    }

    public void writeFile(ArrayList<Product> products) throws IOException
    {

    }
}
