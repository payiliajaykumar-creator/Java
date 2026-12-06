package com.ajay;

public class encapsulation1 {

    private String name;
    private int age;

    public void setname(String name) {
        this.name = name;
    }

    public void setage(int age) {
        this.age = age;
    }
 
    public String getname() {
        return name;
    }

        return age;
    }

    public static void main(String[] args) {

        encapsulation1 E1 = new encapsulation1();

        E1.setage(23);
        E1.setname("Ajay");

        System.out.println(E1.getname());
        System.out.println(E1.getage());
    }
}
