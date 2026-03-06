class A{
    void show(){
        System.out.println("Base Class show()");
    }
}

class B extends A{
    void show(){
        System.out.println("Child Class show()");
    }
}

public class InhertitanceEx {
    A ob=new A();
    ob.show();
}
