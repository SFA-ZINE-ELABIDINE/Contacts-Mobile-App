package com.example.tp_listdesdonnes;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
public class ContactDAO {
    private SQLiteDatabase database;
    private MaBaseSQLite dbHelper;
    public ContactDAO(Context context) {
        dbHelper = new MaBaseSQLite(context);
    }
    public void ajouterContact(Contact contact) {
        database = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(MaBaseSQLite.COL_NOM, contact.getNom());
        values.put(MaBaseSQLite.COL_GSM, contact.getGsm());
        database.insert(MaBaseSQLite.TABLE_CONTACTS, null, values);
        database.close();
    }
    public List<Contact> getAllContacts() {
        List<Contact> contacts = new ArrayList<>();
        database = dbHelper.getReadableDatabase();
        Cursor cursor = database.query(MaBaseSQLite.TABLE_CONTACTS, null,
                null, null, null, null, null);
        if (cursor.moveToFirst()) {
            do {
                Contact c = new Contact();
                c.setId(cursor.getInt(0));
                c.setNom(cursor.getString(1));
                c.setGsm(cursor.getString(2));
                contacts.add(c);
            } while (cursor.moveToNext());
        }
        cursor.close();
        database.close();
        return contacts;
    }
    public void supprimerContact(int id) {
        database = dbHelper.getWritableDatabase();
        database.delete(MaBaseSQLite.TABLE_CONTACTS, MaBaseSQLite.COL_ID + " = ?",
                new String[]{String.valueOf(id)});
        database.close();
    }
    public void modifierContact(Contact contact) {
        database = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(MaBaseSQLite.COL_NOM, contact.getNom());
        values.put(MaBaseSQLite.COL_GSM, contact.getGsm());
        database.update(MaBaseSQLite.TABLE_CONTACTS, values, MaBaseSQLite.COL_ID + " = ?",
                new String[]{String.valueOf(contact.getId())});
        database.close();
    }
    public List<Contact> rechercher(String motCle) {
        List<Contact> contacts = new ArrayList<>();
        database = dbHelper.getReadableDatabase();
        Cursor cursor = database.rawQuery("SELECT * FROM "+MaBaseSQLite.TABLE_CONTACTS+" WHERE "
                        +MaBaseSQLite.COL_NOM+" LIKE ? OR "+MaBaseSQLite.COL_GSM+" LIKE ?",
                new String[]{"%" + motCle + "%", "%" + motCle + "%"});
        while (cursor.moveToNext()) {
                Contact c = new Contact();
                c.setId(cursor.getInt(0));
                c.setNom(cursor.getString(1));
                c.setGsm(cursor.getString(2));
                contacts.add(c);
            }
        cursor.close();
        database.close();
        return contacts;
    }
}