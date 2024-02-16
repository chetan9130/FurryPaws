package com.example.furrypaws;

public class trendinfo {
    String type;
    String breed;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }
    public trendinfo(String type, String breed){
        this.type =type;
        this.breed =breed;
    }
}
