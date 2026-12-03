package com.example.partefinalprojeto_eniac;

import android.content.Context;

public class PreferenciasUsuario {

    public static void salvarUsuario(Context context, String nome, String email,
                                     String telefone, String endereco, String senha) {
        try (UsuarioDatabaseHelper dbHelper = new UsuarioDatabaseHelper(context)) {
            dbHelper.inserirUsuario(nome, email, telefone, endereco, senha);
        }
    }

    public static boolean validarLogin(Context context, String email, String senha) {
        try (UsuarioDatabaseHelper dbHelper = new UsuarioDatabaseHelper(context)) {
            return dbHelper.validarLogin(email, senha);
        }
    }

    public static boolean existeUsuarioCadastrado(Context context) {
        try (UsuarioDatabaseHelper dbHelper = new UsuarioDatabaseHelper(context)) {
            return dbHelper.existeUsuarioCadastrado();
        }
    }

    public static String obterNomeUsuario(Context context) {
        try (UsuarioDatabaseHelper dbHelper = new UsuarioDatabaseHelper(context)) {
            return dbHelper.obterNomeUsuario();
        }
    }
}
