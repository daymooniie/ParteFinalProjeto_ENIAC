package com.example.partefinalprojeto_eniac;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class UsuarioDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "llaguas_usuario.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_USUARIOS = "usuarios";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_NOME = "nome";
    private static final String COLUMN_EMAIL = "email";
    private static final String COLUMN_TELEFONE = "telefone";
    private static final String COLUMN_ENDERECO = "endereco";
    private static final String COLUMN_SENHA = "senha";

    public UsuarioDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE = "CREATE TABLE " + TABLE_USUARIOS + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_NOME + " TEXT, "
                + COLUMN_EMAIL + " TEXT UNIQUE, "
                + COLUMN_TELEFONE + " TEXT, "
                + COLUMN_ENDERECO + " TEXT, "
                + COLUMN_SENHA + " TEXT" + ")";
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USUARIOS);
        onCreate(db);
    }

    public void inserirUsuario(String nome, String email, String telefone, String endereco, String senha) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NOME, nome);
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_TELEFONE, telefone);
        values.put(COLUMN_ENDERECO, endereco);
        values.put(COLUMN_SENHA, senha);

        db.insertWithOnConflict(TABLE_USUARIOS, null, values, SQLiteDatabase.CONFLICT_REPLACE);
        db.close();
    }

    public boolean validarLogin(String email, String senha) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USUARIOS,
                new String[]{COLUMN_ID},
                COLUMN_EMAIL + " = ? AND " + COLUMN_SENHA + " = ?",
                new String[]{email.trim(), senha},
                null, null, null);

        boolean encontrado = cursor.moveToFirst();
        cursor.close();
        db.close();
        return encontrado;
    }

    public boolean existeUsuarioCadastrado() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USUARIOS,
                new String[]{COLUMN_ID},
                null, null, null, null, null);

        boolean existe = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return existe;
    }

    public String obterNomeUsuario() {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLE_USUARIOS,
                new String[]{COLUMN_NOME},
                null, null, null, null, null);

        String nome = cursor.moveToFirst() ? cursor.getString(0) : "";
        cursor.close();
        db.close();
        return nome;
    }
}
