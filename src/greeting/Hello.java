package greeting;

public class Hello
{
    static void main(String[] args)
    {
        greeting.MyName myName = new greeting.MyName();
        myName.setName("Bob");
        myName.sayHello();
    }
}
