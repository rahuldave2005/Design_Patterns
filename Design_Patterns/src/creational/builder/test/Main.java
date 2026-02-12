package creational.builder.test;

import creational.builder.model.Phone;

public class Main {
    public static void main(String[] args) {
        // Naive way for creating objects
        // Problem - To pass parameters in constructor in order when there are multiple data members
        // Phone p1=new Phone("Android",4,"Snapdragon",5.5,4000);
        // System.out.println(p1);

        //Builder Pattern -
        //Instead of passing everything to constructor, we build objects gradually using Builder Class
        Phone p2=new Phone.PhoneBuilder("MAC")
                .setBattery(5000)
                .getPhone();

        // set only required variables , rest will be default
        // ADV - Readable code, Many Optional data members, Makes object creation simple
        // DISADV - Do not use it when 1.there are small objects, 2.only mandatory fields
        System.out.println(p2);

        Phone p3=new Phone.PhoneBuilder("Android").getPhone();
        System.out.println(p3);

        // Steps for Builder Pattern-
        // 1. Make the base class fields final and constructor private , so no one can directly access
        //    Base class data members or create object of it.
        // 2. Create static Builder Class(Inner class) inside base class and take all the parameters
        //    of base class as its data members.
        // 3. Create Setter-Like methods in Builder class in which every data field is set inside it
        //    and same object of Builder is returned.
        // 4. Create a build (getPhone() here) method to get Base Class object

        // We can also introduce Mandatory fields
        // For Ex: Os is compulsory to make a phone, so make constructor of Builder itself
        //         rest all will be default
    }
}
