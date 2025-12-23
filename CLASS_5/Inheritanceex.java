class C1{
    public void m1(){
        System.out.println("c1 ka m1");
    }
}

class C2 extends C1{
    public void m2()
    {
        System.out.println("c2 ak m2");
    }
}

class C3 extends C2{
    public void m3()
    {
        System.out.println("c3 ak m3");
    }
}

public class Inheritanceex {
    public static void main(String[] args) {
        C3 c = new C3();
        c.m1();
        c.m2();
        c.m3();
    }
}
