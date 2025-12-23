class  Outer{
    int a = 10;

    static class Inner{
        int b = 20;
        public void display()
        {
            System.out.println(b);
        }
    }
}



public class DifferenceObjectsCreation {
    public static void main(String[] args) {
        Outer o = new Outer();
        Outer.Inner obj  = new Outer.Inner();
        obj.display();
    }
}
