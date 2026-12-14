package productionline;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class ProductionLineDriver
{
    public static <T> void main(String[] args) throws IOException
    {
        ArrayList<Product> productionLine = new ArrayList<Product>();
        EmployeeInfo employee = new EmployeeInfo();
        ProcessFiles f = new ProcessFiles();

        productionLine.add(new AudioPlayer("JBL","Decent Audio"));
        productionLine.add(new MoviePlayer("LG Screen", new Screen("600x400",60,10)));

        System.out.println(productionLine);
        Collections.sort(productionLine);
        System.out.println("Products Sorted");
        System.out.println(productionLine);
        f.writeFile(productionLine);
        f.writeFile(employee);
        System.out.println(employee);

    }
}
