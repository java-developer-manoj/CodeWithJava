package com.nit.objcetcopy;

/*
 * Deep Copy
 * ---------
 * In Deep Copy,Here we create a copy of an object in different memory location.
 * this is called deep copy.
 *
 * Here we are creating objects in two different memory locations so
 * If we modify the content of one  object it will not reflected by another object.
 *
 * The hashcode of both objects will not be same
 */

class Order {
    int orderId;
    String orderName;

    public Order(int orderId, String orderName) {
        this.orderId = orderId;
        this.orderName = orderName;
    }

    @Override
    public String toString() {
        return "Order{" + "orderId=" + orderId + ", orderName='" + orderName + '\'' + '}';
    }
}


class Customer {
    int custId;
    String custName;
    Order order;

    public Customer(Customer customer) {
        this.custId = customer.custId;
        this.custName = customer.custName;
        this.order = new Order(customer.order.orderId, customer.order.orderName);
    }

    public Customer() {
    }

    @Override
    public String toString() {
        return "Customer{" + "custId=" + custId + ", custName='" + custName + '\'' + ", order=" + order + '}';
    }
}

public class DeepCopy {

    public static void main(String[] args) {
        Customer c1 = new Customer();
        c1.custId = 1;
        c1.custName = "Manoj";
       c1.order=new Order(1,"Apple");

        Customer c2 = new Customer(c1);
//        c2.custId = 2;
//        c2.custName = "Nithin";
//        c2.order=new Order(2,"Mango");

        System.out.println("After deep copy");
        System.out.println(c1.hashCode());
        System.out.println(c2.hashCode());
        System.out.println(c1.order.hashCode());
        System.out.println(c2.order.hashCode());

    }

}
