package com.example.partefinalprojeto_eniac;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class UsuarioMainActivity extends AppCompatActivity {

    private int qtdGalao = 1;
    private int qtdCaixa = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_usuario_main);

        TextView txtQtdGalao = findViewById(R.id.txtQtdGalao);
        TextView txtQtdCaixa = findViewById(R.id.txtQtdCaixa);
        Button btnMenosGalao = findViewById(R.id.btnMenosGalao);
        Button btnMaisGalao = findViewById(R.id.btnMaisGalao);
        Button btnMenosCaixa = findViewById(R.id.btnMenosCaixa);
        Button btnMaisCaixa = findViewById(R.id.btnMaisCaixa);
        Button btnAvancarPedido = findViewById(R.id.btnAvancarPedido);

        btnMaisGalao.setOnClickListener(v -> {
            qtdGalao++;
            txtQtdGalao.setText(String.valueOf(qtdGalao));
        });

        btnMenosGalao.setOnClickListener(v -> {
            if (qtdGalao > 0) {
                qtdGalao--;
                txtQtdGalao.setText(String.valueOf(qtdGalao));
            }
        });

        btnMaisCaixa.setOnClickListener(v -> {
            qtdCaixa++;
            txtQtdCaixa.setText(String.valueOf(qtdCaixa));
        });

        btnMenosCaixa.setOnClickListener(v -> {
            if (qtdCaixa > 0) {
                qtdCaixa--;
                txtQtdCaixa.setText(String.valueOf(qtdCaixa));
            }
        });

        btnAvancarPedido.setOnClickListener(v -> {
            Intent intent = new Intent(UsuarioMainActivity.this, MainActivity3.class);
            intent.putExtra("qtdGalao", qtdGalao);
            intent.putExtra("qtdCaixa", qtdCaixa);
            startActivity(intent);
        });
    }
}
