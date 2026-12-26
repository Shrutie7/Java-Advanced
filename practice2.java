import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class practice2 {
    public static void main(String[] args) {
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
//    Reverse each word in a sentence
//    Check if two strings are anagrams
//    Flatten a list of lists


// 1. Partition numbers into even and odd
//        - Collectors.partitioningBy()
//        2. Find the employee with the highest salary in each department
//        - groupingBy() + maxBy()
//        3. Find employees earning more than the average salary
//        - mapToDouble() + average() + filter()
//        4. Find the top 3 highest distinct numbers
//                - distinct() + sorted() + limit()
//        5. Merge two lists, remove duplicates and sort
//                - Stream.concat() + distinct() + sorted()

        int[] arr = new int[]{1,2,3,4,5};
        Arrays.stream(arr).filter(x->x%2==0).map(n->n*n).mapToObj(c->(int)c).collect(Collectors.toList());

        List<Integer> nums = Arrays.asList(1,2,3,4,5,6,1,2,3);
        nums.stream().mapToInt(Integer::intValue).sum();
        nums.stream().mapToInt(Integer::intValue).min().getAsInt();
        nums.stream().mapToInt(Integer::intValue).average().orElse(0);

        List<String> str = Arrays.asList("ashvi","aryan","shruti");
        str.stream().filter(x->x.startsWith("a")).collect(Collectors.toList());
        str.stream().map(x->x.toUpperCase()).collect(Collectors.toList());
        str.stream().map(x->x.join(",")).collect(Collectors.toList());

        str.stream().sorted(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder())).collect(Collectors.toList());

        nums.stream().distinct().collect(Collectors.toList());




        System.out.println(nums.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().get());

        int n = 3;
        System.out.println(nums.stream().distinct().sorted(Comparator.reverseOrder()).skip(n-1).findFirst().get());

        Set<Integer> set = new HashSet<>();
        nums.stream().filter(p->!set.add(p)).collect(Collectors.toList());

        String str2 = "programming";

        str2.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

        str2.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
                .entrySet().stream().filter(p->p.getValue()==1).map(Map.Entry::getKey).findFirst().get();

        str2.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new ,Collectors.counting()))
                .entrySet().stream().filter(e->e.getValue()>1).map(Map.Entry::getKey).findFirst().get();

        String str3 = "Programming is fun";

        System.out.println(Arrays.stream(str3.split(" ")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));


        System.out.println(Arrays.stream(str3.split(" ")).map(StringBuilder::new).map(StringBuilder::reverse).collect(Collectors.toList()));

        String str7 = "earth";
        String str8 = "heart";

        int[] arr1=str7.chars().sorted().toArray();
        int[] arr2 = str8.chars().sorted().toArray();
        Arrays.equals(arr1,arr2);


        List<List<Integer>> list = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8)
        );

        list.stream().flatMap(x->x.stream()).collect(Collectors.toList());


//        Employee employee = new Employee();
//
//            employee.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
//
//
//        double avgSalary = employee.stream()
//                .mapToDouble(Employee::getSalary)
//                .average()
//                .orElse(0.0);
//
//        List<Employee> result = employee.stream()
//                .filter(e -> e.getSalary() > avgSalary)
//                .collect(Collectors.toList());

    }
}
