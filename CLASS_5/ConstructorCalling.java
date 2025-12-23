class Parent{
    public Parent()
    {
        System.out.println("main Parent hoon.");
    }
}

class Child extends Parent{
    public Child()
    {
        System.out.println("main parent ka child hoon.");
    }
}
public class ConstructorCalling{
    public static void main(String[] args) {
            System.out.println(new Child());
    }
}
