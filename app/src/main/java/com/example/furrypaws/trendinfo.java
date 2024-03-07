package com.example.furrypaws;

public class trendinfo {
    String type1;
    String breed;

    public String getType1() {
        return type1;
    }

    public void setType1(String type1) {
        this.type1 = type1;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }
    public trendinfo(String type1, String breed){
        this.type1 =type1;
        this.breed =breed;
    }
}
