package com.example.furrypaws;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DBHelper extends SQLiteOpenHelper {
    public static final String dbname = "Furrypaws.db";

    public DBHelper(Context context) {
        super(context, "FurryPaws.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase FP) {
        FP.execSQL("create Table user(Username TEXT primary key,Email TEXT,Password TEXT)");
        FP.execSQL("create Table dogs(Image BYTE,Type TEXT ,Breed TEXT,Age TEXT,Color TEXT,Price TEXT,Owner TEXT,PhoneNo TEXT,Gender TEXT,Vaccination TEXT,Deworming TEXT,Certificate TEXT,List TEXT)");
        FP.execSQL("create Table request(Type TEXT primary key,Breed TEXT,Contact TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase FP, int oldVersion, int newVersion) {
        FP.execSQL("drop Table if exists user");
        FP.execSQL("drop Table if exists dogs");
        FP.execSQL("drop Table if exists request");


    }

    public boolean insertData(String username, String email, String password) {
        SQLiteDatabase FP = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("Username", username);
        contentValues.put("Email", email);
        contentValues.put("Password", password);
        long result = FP.insert("user", null, contentValues);
        if (result == -1) return false;
        else return true;
    }

    public boolean checkemail(String email) {
        SQLiteDatabase FP = this.getWritableDatabase();
        Cursor cursor = FP.rawQuery("Select * from user where Email=?", new String[]{email});
        if (cursor.getCount() > 0) return true;
        else return false;
    }

    public boolean checkemailpassword(String email, String password) {
        SQLiteDatabase FP = this.getWritableDatabase();
        Cursor cursor = FP.rawQuery("Select * from user where Email=? and Password=?", new String[]{email, password});
        if (cursor.getCount() > 0) return true;
        else return false;
    }
    public Cursor getRequestData() {
        SQLiteDatabase FP = this.getWritableDatabase();
        return FP.rawQuery("SELECT * FROM request", null);
    }


    public Boolean insertData(byte[] imageInByte, String type1, String breed, String age, String color, String price, String owner, String mono, String male, String vacc1, String dew1, String cer1, String sell1) {
        SQLiteDatabase FP = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("Image", imageInByte);

        contentValues.put("Type", type1);

        contentValues.put("Breed", breed);
        contentValues.put("Age", age);
        contentValues.put("Color", color);
        contentValues.put("Price", price);
        contentValues.put("Owner", owner);
        contentValues.put("PhoneNo", mono);
        contentValues.put("Gender", male);

        contentValues.put("Vaccination", vacc1);

        contentValues.put("Deworming", dew1);

        contentValues.put("Certificate", cer1);

        contentValues.put("List", sell1);


        long result = FP.insert("dogs", null, contentValues);
        if (result == -1) {
            return false;
        } else {
            return true;
        }
    }
    public boolean insertrData(String type, String breed, String con) {
        SQLiteDatabase FP = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("Type", type);
        contentValues.put("Breed", breed);
        contentValues.put("Contact", con);

        long result = FP.insert("request", null, contentValues);
        if (result == -1) return false;
        else return true;
    }


    public Cursor getdata() {

        SQLiteDatabase FP = this.getWritableDatabase();
        Cursor cursor = FP.rawQuery("Select * from dogs WHERE Type= 'Dog'", null);

        return cursor;
    }

    public Cursor getcatdata() {

        SQLiteDatabase FP = this.getWritableDatabase();
        Cursor cursor = FP.rawQuery("Select * from dogs WHERE Type= 'Cat'", null);

        return cursor;
    }

    public Cursor getbirddata() {

        SQLiteDatabase FP = this.getWritableDatabase();
        Cursor cursor = FP.rawQuery("Select * from dogs WHERE Type= 'Bird'", null);

        return cursor;
    }

    public Cursor getalldata() {

        SQLiteDatabase FP = this.getWritableDatabase();
        Cursor cursor = FP.rawQuery("Select * from dogs  ", null);

        return cursor;
    }
    public Cursor searchData(String query) {
        SQLiteDatabase FP = this.getWritableDatabase();
        String[] columns = {"Breed", "Age", "Color"}; // Define the columns you want to search in
        String selection = "Breed LIKE ? OR Age LIKE ? OR Color LIKE ?"; // Define your search criteria
        String[] selectionArgs = {"%" + query + "%", "%" + query + "%", "%" + query + "%"}; // Arguments for your search criteria
        Cursor cursor = FP.query("dogs", null, selection, selectionArgs, null, null, null);
        return cursor;
    }
    public Cursor AvgPrice() {
        SQLiteDatabase FP = this.getWritableDatabase();
        String query = "SELECT Type, Breed, AVG(CAST(Price AS REAL)) AS AvgPrice FROM dogs GROUP BY Type, Breed";
        return FP.rawQuery(query, null);
    }

    public boolean updatePost(String postId, String type, String breed, String age, String color, String price, String phoneNo) {
        SQLiteDatabase FP = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("Type", type);
        contentValues.put("Breed", breed);
        contentValues.put("Age", age);
        contentValues.put("Color", color);
        contentValues.put("Price", price);
        int result = FP.update("dogs", contentValues, "ID=?", new String[]{postId});
        return result > 0;
    }
    public Cursor getTrendingBreeds() {
        SQLiteDatabase FP = this.getWritableDatabase();

        String query = "SELECT Type, Breed, COUNT(*) AS BreedCount FROM dogs GROUP BY Type, Breed ORDER BY BreedCount DESC LIMIT 10";
        return FP.rawQuery(query, null);
    }







}


