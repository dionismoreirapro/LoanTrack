package br.com.example.loantrack;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ConfiguracoesActivity extends AppCompatActivity {

    private Spinner spinnerOrdenacao;
    private CheckBox checkSugestoes, checkModoNoturno, checkDestaques;
    private Button btnRestaurar;
    private PreferenciasManager preferenciasManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_configuracoes);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        setTitle(R.string.config_titulo);

        preferenciasManager = new PreferenciasManager(this);

        spinnerOrdenacao = findViewById(R.id.spinnerOrdenacao);
        checkSugestoes = findViewById(R.id.checkSugestoes);
        checkModoNoturno = findViewById(R.id.checkModoNoturno);
        checkDestaques = findViewById(R.id.checkDestaques);
        btnRestaurar = findViewById(R.id.btnRestaurar);

        carregarConfiguracoes();
        configurarListeners();
    }

    private void carregarConfiguracoes() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.opcoes_ordenacao,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerOrdenacao.setAdapter(adapter);
        spinnerOrdenacao.setSelection(preferenciasManager.getOrdenacao());

        checkSugestoes.setChecked(preferenciasManager.getSugestoes());
        checkModoNoturno.setChecked(preferenciasManager.getModoNoturno());
        checkDestaques.setChecked(preferenciasManager.getDestaques());
    }

    private void configurarListeners() {
        btnRestaurar.setOnClickListener(v -> {
            preferenciasManager.restaurarPadroes();
            carregarConfiguracoes();
            Toast.makeText(this, R.string.config_padrao_restaurado, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_configuracoes, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_salvar_config) {
            salvarConfiguracoes();
            return true;
        } else if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void salvarConfiguracoes() {
        preferenciasManager.salvarOrdenacao(spinnerOrdenacao.getSelectedItemPosition());
        preferenciasManager.salvarSugestoes(checkSugestoes.isChecked());
        preferenciasManager.salvarModoNoturno(checkModoNoturno.isChecked());
        preferenciasManager.salvarDestaques(checkDestaques.isChecked());

        Toast.makeText(this, R.string.config_salvas, Toast.LENGTH_SHORT).show();

        Intent resultIntent = new Intent();
        setResult(RESULT_OK, resultIntent);
        finish();
    }
}