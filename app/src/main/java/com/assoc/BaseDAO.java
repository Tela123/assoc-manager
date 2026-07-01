package com.assoc;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

import com.assoc.database.DatabaseHelper;

public class BaseDAO {

    protected SQLiteDatabase db;
    protected DatabaseHelper helper;

    public BaseDAO(Context context) {
        helper = new DatabaseHelper(context);
        db = helper.getWritableDatabase();
    }
}