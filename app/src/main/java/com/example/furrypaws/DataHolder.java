package com.example.furrypaws;

public class DataHolder {
    public String Type1,Type2,Type3,breed,age,color1,male,female,vacc1,vacc2,dew1,dew2,cer1,cer2,sell1,adopt1;

    public String getType1() {
        return Type1;
    }

    public void setType1(String type1) {
        Type1 = type1;
    }

    public String getType2() {
        return Type2;
    }

    public void setType2(String type2) {
        Type2 = type2;
    }

    public String getType3() {
        return Type3;
    }

    public void setType3(String type3) {
        Type3 = type3;
    }

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getColor1() {
        return color1;
    }

    public void setColor1(String color) {
        this.color1 = color1;
    }

    public String getMale() {
        return male;
    }

    public void setMale(String male) {
        this.male = male;
    }

    public String getFemale() {
        return female;
    }

    public void setFemale(String female) {
        this.female = female;
    }

    public String getVacc1() {
        return vacc1;
    }

    public void setVacc1(String vacc1) {
        this.vacc1 = vacc1;
    }

    public String getVacc2() {
        return vacc2;
    }

    public void setVacc2(String vacc2) {
        this.vacc2 = vacc2;
    }

    public String getDew1() {
        return dew1;
    }

    public void setDew1(String dew1) {
        this.dew1 = dew1;
    }

    public String getDew2() {
        return dew2;
    }

    public void setDew2(String dew2) {
        this.dew2 = dew2;
    }

    public String getCer1() {
        return cer1;
    }

    public void setCer1(String cer1) {
        this.cer1 = cer1;
    }

    public String getCer2() {
        return cer2;
    }

    public void setCer2(String cer2) {
        this.cer2 = cer2;
    }

    public String getSell1() {
        return sell1;
    }

    public void setSell1(String sell1) {
        this.sell1 = sell1;
    }

    public String getAdopt1() {
        return adopt1;
    }

    public void setAdopt1(String adopt1) {
        this.adopt1 = adopt1;
    }

    public DataHolder(String type1, String type2, String type3, String breed, String age, String color, String male, String female, String vacc1, String vacc2, String dew1, String dew2, String cer1, String cer2, String sell1, String adopt1) {
        Type1 = type1;
        Type2 = type2;
        Type3 = type3;
        this.breed = breed;
        this.age = age;
        this.color1 = color;
        this.male = male;
        this.female = female;
        this.vacc1 = vacc1;
        this.vacc2 = vacc2;
        this.dew1 = dew1;
        this.dew2 = dew2;
        this.cer1 = cer1;
        this.cer2 = cer2;
        this.sell1 = sell1;
        this.adopt1 = adopt1;
    }
}

