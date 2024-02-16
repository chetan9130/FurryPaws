package com.example.furrypaws;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.ImageView;

public class DBHelper extends SQLiteOpenHelper {
    public static final String dbname = "Furrypaws.db";

    public DBHelper(Context context) {
        super(context, "FurryPaws.db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase FP) {
        FP.execSQL("create Table user(Username TEXT primary key,Email TEXT,Password TEXT)");
        FP.execSQL("create Table dogs(Image BYTE,Type TEXT ,Breed TEXT,Age TEXT,Color TEXT,Gender TEXT,Vaccination TEXT,Deworming TEXT,Certificate TEXT,List TEXT)");

    }

    @Override
    public void onUpgrade(SQLiteDatabase FP, int oldVersion, int newVersion) {
        FP.execSQL("drop Table if exists user");
        FP.execSQL("drop Table if exists dogs");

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









    public Boolean insertData(byte[] imageInByte,String type1, String breed, String age, String color, String male, String vacc1, String dew1, String cer1, String sell1) {
        SQLiteDatabase FP = this.getWritableDatabase();
       ContentValues contentValues = new ContentValues();
        contentValues.put("Image", imageInByte);

        contentValues.put("Type", type1);

        contentValues.put("Breed", breed);
        contentValues.put("Age", age);
        contentValues.put("Color", color);
        contentValues.put("Gender", male);

        contentValues.put("Vaccination", vacc1);

        contentValues.put("Deworming", dew1);

        contentValues.put("Certificate", cer1);

        contentValues.put("List", sell1);


        long result= FP.insert("dogs", null, contentValues);
        if(result==-1) {
            return false;
        }
        else{
            return true;
        }
    }
    public Cursor getdata() {

        SQLiteDatabase FP = this.getWritableDatabase();
        Cursor cursor = FP.rawQuery("Select * from dogs WHERE Type= 'Dog'",null);

        return cursor;
    }
    public Cursor getcatdata() {

        SQLiteDatabase FP = this.getWritableDatabase();
        Cursor cursor = FP.rawQuery("Select * from dogs WHERE Type= 'Cat'",null);

        return cursor;
    }
    public Cursor getbirddata() {

        SQLiteDatabase FP = this.getWritableDatabase();
        Cursor cursor = FP.rawQuery("Select * from dogs WHERE Type= 'Bird'",null);

        return cursor;
    }
    public Cursor getalldata() {

        SQLiteDatabase FP = this.getWritableDatabase();
        Cursor cursor = FP.rawQuery("Select * from dogs  ",null);

        return cursor;
    }


}
