package productionline;

import accountgenerator.Employee;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmployeeInfo
{
    StringBuilder name;
    String code;
    String deptId;
    Pattern p;
    Scanner in;

    public EmployeeInfo()
    {
        in = new Scanner(System.in);
        name = new StringBuilder();
        p = Pattern.compile("[A-Z][a-z]{3}[0-9]{2}");

        setName();
        setDeptId();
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
        boolean found;
        StringBuilder name = new StringBuilder(inputName());

        found = checkName(name);

        if (found)
        {
            this.name = name;
            createEmployeeCode(name);
        }
        else
        {
            System.out.println("Wrong Data! Default values will be used instead");
            this.name.append("guest");
            this.code = "guest";
        }
    }

    private void createEmployeeCode(StringBuilder name)
    {
        int pos;
        String tempName;

        tempName = (name.substring(0,1));
        pos = name.indexOf(" ");
        tempName = tempName + (name.substring(pos+1));
        this.code = tempName;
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
        int found;
        found = name.indexOf(" ");
        if(found < 0)
            return false;
        else
            return true;
    }

    public String getDeptId()
    {
        return this.deptId;
    }

    private void setDeptId()
    {
        boolean correct;
        String id = getId();
        correct = validId(id);
        System.out.println(correct);
        if(correct)
        {
            id = reverseString(id);
            this.deptId = id;
        }
        else
            this.deptId = "None01";
    }

    private String getId()
    {
        String id = "";
        System.out.println("Please fill in the Department ID: ");
        id = in.next();

        return id;
    }

    private boolean validId(String id)
    {
        Matcher match = p.matcher(id);

        return match.matches();
    }

    public String reverseString(String id)
    {
        char c = id.charAt(id.length()-1);
        if(id.length() == 1)
            return Character.toString(c);

        return c + reverseString(id.substring(0,id.length()-1));
    }

    public String toString()
    {
        return  "\n" +
                "Employee Code      :   " + this.code + "\n" +
                "Department Number  :   " + this.deptId + "\n";
    }
}
