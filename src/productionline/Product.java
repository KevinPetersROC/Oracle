package productionline;

import java.util.Date;

public abstract class Product implements Item,Comparable<Product>
{
    public int serialNumber;
    public String manufacturer;
    public Date manufacturedOn;
    public String name;
    public static int currentProductionNumber = 1;

    public int compareTo(Product p2)
    {
        return name.compareTo(p2.getName());
    }

    public Product (String name)
    {
        this.name = name;
        serialNumber = currentProductionNumber++;
        manufacturer = Item.manufacturer;
        manufacturedOn = new Date();
    }

    @Override
    public void setProductionNumber(int productionNumber)
    {
        currentProductionNumber = productionNumber;
    }

    @Override
    public void setName(String name)
    {
        this.name = name;
    }

    @Override
    public String getName()
    {
        return name;
    }

    @Override
    public Date getManufactureDate()
    {
        return manufacturedOn;
    }

    @Override
    public int getSerialNumber()
    {
        return serialNumber;
    }

    public String toString()
    {
        return "\n" +
                "Manufacturer   : " + manufacturer + "\n" +
                "Serial Number  : " + serialNumber + "\n" +
                "Date           : " + manufacturedOn + "\n" +
                "Name           : " + name + "\n";
    }
}
