package Collection.OOPS.humans;

//MULTILEVEL INHERITENCE --> CHILD IS INHERITING FROM PARENT AND PARENT IS INHERITING FROM CHILD
//CHILD IS INHERITING PROPERTIES AND METHOD OF BOTH PARENT AND GRANDPARENT
public class Child extends Parent{

    public Child(int age,String name){
        super(age,name);//parent class ka constructor call kra rhe h but this is hiden no need to call explicitly
        System.out.println("Child constructor called");
    }

    public void childMethod(){
        System.out.println("Child method called");
        super.parentMethod();// super can be used inside method also not just only in constructor
    }
}
