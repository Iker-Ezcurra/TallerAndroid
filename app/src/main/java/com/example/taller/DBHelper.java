package com.example.taller;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "taller.db";
    private static final int DATABASE_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE Coche (" +
                "matricula TEXT PRIMARY KEY," +
                "marca TEXT," +
                "modelo TEXT," +
                "km INTEGER," +
                "numero_bastidor TEXT)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS Coche");
        onCreate(db);
    }

    // INSERTAR COCHE
    public boolean insertarCoche(Coche coche) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();

        values.put("matricula", coche.getMatricula());
        values.put("marca", coche.getMarca());
        values.put("modelo", coche.getModelo());
        values.put("km", coche.getKm());
        values.put("numero_bastidor", coche.getNumeroBastidor());

        long resultado = db.insert("Coche", null, values);
        return resultado != -1;
    }

    // BORRAR COCHE
    public int borrarCoche(String matricula) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete("Coche", "matricula=?", new String[]{matricula});
    }

    // OBTENER TODOS LOS COCHES
    public ArrayList<Coche> obtenerCoches() {
        ArrayList<Coche> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM Coche", null);

        if (cursor.moveToFirst()) {
            do {
                lista.add(new Coche(
                        cursor.getString(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getInt(3),
                        cursor.getString(4)
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return lista;
    }
}
