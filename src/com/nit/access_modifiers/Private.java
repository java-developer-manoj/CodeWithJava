package com.nit.access_modifiers;

class PrivateTest {
    private String name;
    private Integer age;

    public static void main(String[] args) {
        PrivateTest emp = new PrivateTest();
//         emp.name ="Manoj"; private access modifiers  allowed within the same class
    }
}


public class Private{
    public static void main(String[] args) {
        PrivateTest emp = new PrivateTest();
         //emp.name ="Manoj"; private access modifiers not allowed in other class
    }
}
