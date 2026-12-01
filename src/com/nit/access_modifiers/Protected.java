package com.nit.access_modifiers;

class ProtectedParent{
    protected  String name;
}
public class Protected {
    protected    String phone_no;

    public static void main(String[] args) {
        ProtectedParent parent=new ProtectedParent();
        parent.name="hello";// out side of the class allowed
    }

}
