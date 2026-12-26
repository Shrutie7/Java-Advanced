import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Streams {
//    Filter evens and square them
//    Sum, average, max and min of nums
//    Count the words starting with "a"
//    Convert all words to uppercase
//    Join the words with a comma
//    Sort the words alphabetically, then by length
//    Remove duplicates from nums

//    Second highest number
//    Nth highest (make N a variable)
//    Find the duplicates in nums
//    Frequency of each character in str
//    First non-repeated character in str
//    First repeated character in str
//    Frequency of each word in words
//    Check if two strings are anagrams
//    Reverse each word in a sentence
//    Flatten a list of lists
    public static void main(String[] args){

        List<Integer> nums = Arrays.asList(1,2,3,4,5,6,7);
        nums.stream().filter(x->x%2==0).map(x->x*x).collect(Collectors.toList());

        nums.stream().mapToInt(Integer::intValue).sum();
        nums.stream().reduce(0,Integer::sum);

        nums.stream().mapToInt(Integer::intValue).average();
        nums.stream().mapToInt(Integer::intValue).max();

        List<String> names = Arrays.asList("shruti","anuradha","ashish");
        names.stream().filter(c->c.startsWith("a")).count();

        names.stream().map(e->e.toUpperCase()).collect(Collectors.toList());

        names.stream().collect(Collectors.joining(", "));

        names.stream().sorted().forEach(System.out::println);
        names.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());

        names.stream().sorted(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder())).toList();
        List<Integer> nums2 = Arrays.asList(1,2,3,4,5,6,1,2,3,4);
        nums2.stream().distinct().collect(Collectors.toList());


       List<Integer> nums5 = Arrays.asList(5, 2, 8, 3, 8, 1, 4, 2);
       String str = "programming";


        //    Second highest number
        nums5.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();

        //    Nth highest (make N a variable)
        int n = 3;
        nums5.stream().distinct().sorted(Comparator.reverseOrder()).skip(n-1).findFirst().get();

        //    Find the duplicates in nums
        //set
        Set<Integer> set = new HashSet<>();
        nums5.stream().filter(p->!set.add(p)).distinct().collect(Collectors.toList());


        //    Frequency of each character in str
        str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));



        List<Employee> employee = new ArrayList<>();

        //second highestsalary
        employee.stream().map(e->e.getSalary()).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();

        //group employee by department
        employee.stream().collect(Collectors.groupingBy(Employee::getDepartment));

        //department wise first highest salary
        employee.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));


        //find duplicates
        nums5.stream().filter(p->!set.add(p)).distinct().collect(Collectors.toList());

        //frequency
        str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        //first non repeating - linked hash map to maintain insertion order
        str.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(e->e.getValue()==1).map(Map.Entry::getKey).findFirst().orElse(null);

        //first repeating character
        str.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(e->e.getValue()>1).map(Map.Entry::getKey).findFirst().orElse(null);

    }
}

class Employee {

    private int id;
    private String name;
    private String department;
    private String city;
    private double salary;

    public Employee(int id, String name, String department,
                    String city, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.city = city;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public String getCity() {
        return city;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return id + " " + name + " " + department + " " + salary;
    }
}
