package Collection.OOPS.staticKeyword;

public class Student {

    //sare obj share krre h count ko & attached to class Student
    public static int count = 0 ; //isko instance se access na krke count ko class se access kre // yeh static variable w/o class ka object create hue bhi initialise hojaiga with wtv value u give here


    public static String schoolName = "DPS";//so shared schoolName field across all instance of Student class // SAVES MEMORY ONLY 1 COPY SARE STUDENT SHARE KRRE

    private String name;

    private int id;

    private int age;

    public Student(){count++;}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    //METHOD STATIC


    public static void getCount() {
        System.out.println("Total students: "+count);
//        System.out.println(age); Non-static FIELD 'age' cannot be referenced from a static context
    }

    //static block
    static {
        System.out.println("Hello");
    }
}
