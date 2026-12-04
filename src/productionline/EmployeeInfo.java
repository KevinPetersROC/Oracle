package productionline;

import accountgenerator.Employee;

import java.util.Scanner;

public class EmployeeInfo
{
    StringBuilder name;
    String code;

    public EmployeeInfo()
    {
        name = new StringBuilder();
        setName();
    }

    public StringBuilder getName()
    {
        return this.name;
    }

    public String getCode()
    {
        return this.code;
    }

    private void setName()
    {
        setName();
        checkName(name);
    }

    private void createEmployeeCode(StringBuilder name)
    {

    }

    private String inputName()
    {
        String name = "";
        System.out.println("Please enter first and last name: ");
        Scanner in = new Scanner(System.in);
        name = in.nextLine();
        in.close();
        return name;
    }

    private boolean checkName(StringBuilder name)
    {

    }
}
