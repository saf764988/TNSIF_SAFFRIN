package com.tnsif.entityclass;

public class CustomerDemo {
    public static void main(String[] args) {
        Customer c1 = new Customer();

        c1.setId(101);
        c1.setName("Saf");
        c1.setCity("Bangalore");

        System.out.println("ID: " + c1.getId() +  "NAME: " + c1.getName() + "CITY: " + c1.getCity());
    }
}

