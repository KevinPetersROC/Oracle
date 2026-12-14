package productionline;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ViewFileInfo
{
    static void main(String[] args) throws FileNotFoundException, IOException
    {
        try(BufferedReader br = new BufferedReader(new FileReader("C:/LineTests/TestResults.txt")))
        {
            StringBuilder contents = new StringBuilder();
            String line = br.readLine();

            while (line != null)
            {
                contents.append(line);
                contents.append(System.lineSeparator());
                line = br.readLine();
            }
            String finalContent = contents.toString();
            System.out.println(finalContent);
        }
    }
}
