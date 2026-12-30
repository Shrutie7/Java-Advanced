package Collection.OOPS.accessModifiers;

public class AccessModifierMain {
    public static void main(String[] args) {
        //keyword -> which decide visibility of class/method/members
        //public , private , protected , default(no keyword)
    }
}

//class ke upar 2 hi access modifier public and default(nothing no access modifier), private class nhi hoti h
//default class -> object of this class cannot be created outside package

//public -> any class/field/method/constructor can be accessed across packages ANYWHERE
//private -> only accessible in same class only CLASS LEVEL
//protected -> wahi access krsaktah jo extend krra h
//default ->no keyword same package me koi bhi call kra sakta h not outside package at PACKAGE LEVEL only package private

/*
Context/Access Modifier         private            default(no modifier)         protected                                public
Same class                        yes                 yes                         yes                                      yes
Same Package                      no                  yes                         yes(imp)*even if not extending           yes
subclass (same package)           no                  yes                         yes                                      yes
subclass(different package)       no                   no                         yes                                      yes
Different Package(non subclass)   no                   no                         no                                       yes
*/