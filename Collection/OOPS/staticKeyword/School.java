package Collection.OOPS.staticKeyword;

//singleton - EAGER INITIALIZATION - THREAD SAFE --> no null check pehle hi initialise krdiye
//school static hai -> iska matlab ye variable class-level hota hai, object-level nahi.
//Java me static fields class load hote hi initialize ho jaate hain.
//JVM me ek class ek hi baar load hoti hai (per ClassLoader). JVM class initialization thread-safe hota hai, static init ek hi baar hota hai.
//So new School sinf ek hi baar execute hota hai -jab School class first time Load hoti hai.
//Isliye ek hi object ban gaya aur school me store ho gaya.
//Private constructor kisi aur ko new School karne hi nahi deta
//getInstance() bas wahi existing object return karta hai
public class School {

    private static School school = new School(); //private constructor access yahi pehyahi krdiye h
    // dusre class se ek bhi object nhi create krpaenge kyuki yaha private constructor h hence ham iss class me static method banate h getInstance TO ACCESS FROM CLASS


    //private constructor

    private School(){
    }
    //ek hi instance return hogi har bar making sure ki ek hi object create ho
    public static School getInstance(){return school;}
}
//Tumne object getInstance() me nahi banaya. Tumne object static field me pehle hi bana diya.
// Class load ek baar hoti hai, so object bhi ek hi baar banega. Private constructor bahar se object banne nahi deta.