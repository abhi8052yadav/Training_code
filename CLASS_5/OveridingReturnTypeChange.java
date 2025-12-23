class Parent{
    public Object m1(){
        return new Object();
    }
}
class Child extends Parent{
    @Override
    public Object m1(){//here you can return Object claas or the subclasses which are child of object.e.g. Number,String etc.

        return new Object();
    }
}




public class OveridingReturnTypeChange{
    
}