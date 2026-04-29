package com.nit.objcetcopy;

/*
 * Shallow Copy
 * ------------
 * In shallow copy,we are creating new reference variable and
 * it will pointing to the old existing object if we make changes
 * on any one of the object ,the original object data will be modified.
 *
 * Here we have one object multiple references.
 *
 * The hashcode of the all the reference is same because all the references
 * pointing to the same object.
 *
 */


class Address {
    String city;
    String state;

    public Address(String city, String state) {
        this.city = city;
        this.state = state;
    }

    @Override
    public String toString() {
        return "Address{" +
                "city='" + city + '\'' +
                ", state='" + state + '\'' +
                '}';
    }
}
class Employee {
    int empId;
    String empName;
    Address address;
    public Employee() {

    }

    public Employee(Employee emp) {
        this.empId = emp.empId;
        this.empName = emp.empName;
        this.address=emp.address;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", empName='" + empName + '\'' +
                ", address=" + address +
                '}';
    }
}

public class ShallowCopy {

    public static void main(String[] args) {

        Address address=new Address("hyd","ts");

        Employee emp = new Employee();
        emp.empId = 1;
        emp.empName = "Manoj";
        emp.address=address;

        System.out.println("Before Shallow Copy");
        System.out.println(emp);

        Employee emp1 = new Employee(emp);
        System.out.println(emp1);
        emp1.empId = 2;
        emp1.empName = "Nithin";
        emp1.address.city="vizag";
         emp1.address.state="ap";

        System.out.println("After Shallow Copy");
        System.out.println(emp);
        System.out.println(emp1);

    }

}
