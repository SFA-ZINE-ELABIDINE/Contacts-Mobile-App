package com.example.tp_listdesdonnes;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
public class MaBaseSQLite extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "Repertoire.db";
    public static final int DATABASE_VERSION = 1;
    public static final String TABLE_CONTACTS = "Contacts";
    public static final String COL_ID = "id";
    public static final String COL_NOM = "nom";
    public static final String COL_GSM = "gsm";
    private static final String SQL_CREATE = "CREATE TABLE " + TABLE_CONTACTS + " (" +
            COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
            COL_NOM + " TEXT NOT NULL, " +
            COL_GSM + " TEXT NOT NULL);";
    private static final String SQL_DELETE = "DROP TABLE IF EXISTS " + TABLE_CONTACTS;
    public MaBaseSQLite(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQL_CREATE);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL(SQL_DELETE);
        onCreate(db);
    }
}
