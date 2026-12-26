import java.util.*;

public class Practice{
    public static void main(String[] args){

    }

    public static String ReverseString(String str){
        String revStr = "";
        for(int i = str.length()-1;i>=0;i--){
            revStr+=str.charAt(i);
        }
        return revStr;


//        StringBuilder stringBuilder = new StringBuilder(str).reverse();
//        return stringBuilder.toString();
//
//        StringBuffer stringBuffer = new StringBuffer(str).reverse();
//        return stringBuffer.toString();
    }

    public static boolean ispal(String str){
        //2 pointer
        int left = 0 ;
        int right = str.length()-1;
        while(right>left){
            if(str.charAt(right)!=str.charAt(left)){
                return false;
            }
        }
        return true;
    }

    public static boolean isPal2(String str){
        //String builder

        StringBuilder stringbuilder = new StringBuilder();
        for(int i = str.length()-1;i>=0;i--){
            stringbuilder.append(str.charAt(i));
        }
        return str.equals(stringbuilder);
    }

    //O(n logn) bcoz of sorting
    public static boolean isAnagram1(String str1, String str2){
        char [] charArr1 = str1.toCharArray();
        char[] charArr2 = str2.toCharArray();

        Arrays.sort(charArr1);
        Arrays.sort(charArr2);

        return Arrays.equals(charArr1,charArr2);
    }

    //O(n)
    public static boolean isAnagram2(String str1, String str2){
        Map<Character,Integer> map = new HashMap<>();
        for(char c:str1.toCharArray()){

            map.put(c,map.getOrDefault(c,0)+1);

        }
        for(char c : str2.toCharArray()){
            map.put(c,map.getOrDefault(c,0)-1);
        }
//        for(int count : map.values()){
//            if(count==0){
//                return true;
//            }
//            return false;
//        }
        return map.values().stream().allMatch(x->x==0);
    }

    public static int countFrequecy(String str, char c){
        Map<Character,Integer> map = new HashMap<>();

        for(char ch : str.toCharArray()){
//            map.put(ch,map.getOrDefault(ch,0)+1);

            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }else{
                map.put(ch,1);
            }
        }
        return map.get(c);
    }

    public static Character firstNonRepeatingCharacter(String str, char c){
        Map<Character,Integer> map = new LinkedHashMap<>();

        for(char ch : str.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(Map.Entry<Character,Integer> entry : map.entrySet()){
            if(entry.getValue()==1){
                return entry.getKey();
            }
        }
        return null;
    }

    public static int[] findDuplicates(int[] arr){
        Set<Integer> set = new HashSet<>();
        Set<Integer> res = new HashSet<>();

        for(int i = 0 ; i <arr.length; i++){
            if(!set.contains(arr[i])){
                set.add(arr[i]);
            }else{
                res.add(arr[i]);
            }
        }
        return res.stream().mapToInt(Integer::intValue).toArray();
    }

    public static int[] removeDuplicates(int[] arr){
        Set<Integer> set = new HashSet<>();
        for(int i = 0 ; i < arr.length;i++){
            set.add(arr[i]);
        }
        return set.stream().mapToInt(Integer::intValue).toArray();
    }

    public static int findSecondLargest(int[] arr){
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int i = 0 ; i<arr.length;i++){
            if(arr[i]>largest){
                secondLargest = largest;
                largest = arr[i];
            }
            if(arr[i]>secondLargest&&arr[i]!=largest){
                secondLargest=arr[i];
            }
        }
        return secondLargest;
    }

    public static int missingNo(int[] arr){
        int expectedSum = 0 ;
        int actualSum = 0 ;

        for(int i= 0 ; i < arr.length;i++){
            expectedSum+=arr[i];
        }
        for(int i = 1 ; i <arr.length+1;i++){
            actualSum+=arr[i];
        }
        return actualSum-expectedSum;
    }

    public static int[] moveZeroesToEnd(int[] arr){
        int index = 0;

        for(int i = 0 ; i<arr.length;i++){
            //current element 0 nhi h
            if(arr[i]!=0){
                arr[index]=arr[i];
                index++;
            }
        }
        //last k ele ko 0 banaenge
        while(index<arr.length){
            arr[index]=0;
            index++;
        }
        return arr;
    }

    public static int[] twoSum1(int[] arr, int target){
        for(int i = 0 ; i < arr.length ; i++){
            for(int j = 0 ; j <arr.length; j++){
                if(arr[i]+arr[j]==target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{};
    }
    public static int[] twoSum2(int[] arr, int target) {

        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i<arr.length;i++){
            int compliment = target-arr[i];
            if(map.containsKey(compliment)){
                return new int[] {map.get(compliment),i};
            }
            map.put(arr[i],i);
        }
        return new int[]{};
    }


    }
