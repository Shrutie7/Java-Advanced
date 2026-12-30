package Collection.OOPS.staticKeyword;


public class Utils { //isko interface bhi bana sakte h ab iska koi object nhi bana sakta h

 public static final double PI;

 static {
     PI = 3.14159;
 }

 public static int max(int a, int b){
     if(a>b){
         return a;
     }
     return b ;
 }

 public static int min(int a, int b){
     if(a<b){
         return a;
     }
     return b;
 }

 public static String trimAndUpperCase(String str){
     if(str!=null){
         return str.trim().toUpperCase();
     }
     return null;
 }


}
