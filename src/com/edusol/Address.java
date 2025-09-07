package com.edusol;

public class Address {

    private  int houseNo;
    private String city;
    private  int pin_code;


    public void setHouseNo(int houseNo) {
        System.out.println("setter method houseNo ");
        this.houseNo = houseNo;
    }
    public void setCity(String city) {
        System.out.println("setter method city ");
        this.city = city;
    }
    public void setPin_code(int pin_code) {
        System.out.println("setter method pin_code ");
        this.pin_code = pin_code;
    }

    @Override
    public String toString() {
        return "Address{" +
                "houseNo=" + houseNo +
                ", city='" + city + '\'' +
                ", pin_code=" + pin_code +
                '}';
    }
}
