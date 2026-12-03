package com.example.partefinalprojeto_eniac;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Objects;

public class PagamentoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_pagamento);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left + dpToPx(25), systemBars.top + dpToPx(25), systemBars.right + dpToPx(25), systemBars.bottom + dpToPx(25));
            return insets;
        });

        ImageView setaVoltar = findViewById(R.id.setaVoltar);
        setaVoltar.setOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        String rua = getIntent().getStringExtra("rua");
        String numero = getIntent().getStringExtra("numero");
        String cep = getIntent().getStringExtra("cep");
        String tipoEntrega = getIntent().getStringExtra("tipoEntrega");
        String tipoPagamento = getIntent().getStringExtra("tipoPagamento");

        LinearLayout layoutCartao = findViewById(R.id.layoutCartao);
        LinearLayout layoutPix = findViewById(R.id.layoutPix);
        LinearLayout layoutDinheiro = findViewById(R.id.layoutDinheiro);

        EditText editNumeroCartao = findViewById(R.id.editNumeroCartao);
        EditText editValidade = findViewById(R.id.editValidade);
        EditText editCvv = findViewById(R.id.editCvv);
        EditText editNomeTitular = findViewById(R.id.editNomeTitular);
        Button btnCopiarPix = findViewById(R.id.btnCopiarPix);
        Button btConfirmarPagamento = findViewById(R.id.btConfirmarPagamento);

        // Show appropriate layout based on payment method
        String pagamento = Objects.requireNonNullElse(tipoPagamento, "Cartão");
        switch (pagamento) {
            case "Pix":
                layoutPix.setVisibility(View.VISIBLE);
                break;
            case "Dinheiro":
                layoutDinheiro.setVisibility(View.VISIBLE);
                break;
            case "Cartão":
            default:
                layoutCartao.setVisibility(View.VISIBLE);
                break;
        }

        btnCopiarPix.setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Chave Pix", "11951084655");
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Chave Pix copiada para a área de transferência!", Toast.LENGTH_SHORT).show();
        });

        btConfirmarPagamento.setOnClickListener(v -> {
            // Visual validation (non-functional mock)
            if ("Cartão".equals(pagamento)) {
                String numCartao = editNumeroCartao.getText().toString().trim();
                String validade = editValidade.getText().toString().trim();
                String cvv = editCvv.getText().toString().trim();
                String titular = editNomeTitular.getText().toString().trim();

                if (TextUtils.isEmpty(numCartao) || TextUtils.isEmpty(validade) || TextUtils.isEmpty(cvv) || TextUtils.isEmpty(titular)) {
                    Toast.makeText(this, "Preencha todos os dados do cartão para continuar", Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            Toast.makeText(this, "Pagamento simulado com sucesso!", Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(this, MainActivity4.class);
            intent.putExtra("rua", rua);
            intent.putExtra("numero", numero);
            intent.putExtra("cep", cep);
            intent.putExtra("tipoEntrega", tipoEntrega);
            intent.putExtra("tipoPagamento", tipoPagamento);
            startActivity(intent);
        });
    }

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }
}
