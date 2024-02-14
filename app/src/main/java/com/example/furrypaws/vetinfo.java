package com.example.furrypaws;

public class vetinfo {
    String name;
    String address;
   String num;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getNum() {
        return num;
    }

    public void setNum(String num) {
        this.num = num;
    }

    public vetinfo(String name, String address, String num) {
        this.name = name;
        this.address = address;
        this.num = num;
    }
}
