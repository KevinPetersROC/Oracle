package accountgenerator;

import java.io.*;

import static java.util.Collections.reverse;

public class AccountGenerator
{
    static void main(String[] args) throws ClassNotFoundException
    {
        Employee emp = new Employee();
        serializeData(emp);
        Employee emp2 = (Employee) deSerialize();
        System.out.println(emp2);
    }

    public static void serializeData(Employee emp)
    {
        try(FileOutputStream fos = new FileOutputStream("employee.ser"); ObjectOutputStream oos = new ObjectOutputStream(fos);)
        {
            oos.writeObject(emp);
            System.out.println("Data serialized in employee.ser");
        }
        catch (IOException io)
        {
            io.printStackTrace();
        }
    }

    public static Object deSerialize() throws ClassNotFoundException
    {
        try(FileInputStream fis = new FileInputStream("employee.ser"); ObjectInputStream ois = new ObjectInputStream(fis))
        {
            return ois.readObject();
        }
        catch (IOException io)
        {
            io.printStackTrace();
            return null;
        }
    }
}
