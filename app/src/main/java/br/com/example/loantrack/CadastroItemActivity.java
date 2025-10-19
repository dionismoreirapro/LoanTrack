package br.com.example.loantrack;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import java.util.Date;

public class CadastroItemActivity extends AppCompatActivity {

    private EditText editNomeItem, editDescricao;
    private Spinner spinnerCategoria;
    private RadioGroup radioGroupEstado;
    private CheckBox checkEmprestavel;

    private boolean modoEdicao = false;
    private Item item;
    private PreferenciasManager preferenciasManager;
    private ItemViewModel itemViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cadastro_item);

        preferenciasManager = new PreferenciasManager(this);
        itemViewModel = new ViewModelProvider(this).get(ItemViewModel.class);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        editNomeItem = findViewById(R.id.editNomeItem);
        editDescricao = findViewById(R.id.editDescricao);
        spinnerCategoria = findViewById(R.id.spinnerCategoria);
        radioGroupEstado = findViewById(R.id.radioGroupEstado);
        checkEmprestavel = findViewById(R.id.checkEmprestavel);

        if (preferenciasManager.getSugestoes()) {
            editNomeItem.setHint(R.string.hint_nome_item);
            editDescricao.setHint(R.string.hint_descricao);
        }

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.categorias_itens,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategoria.setAdapter(adapter);

        Intent intent = getIntent();
        if (intent != null && intent.getBooleanExtra("MODO_EDICAO", false)) {
            modoEdicao = true;
            item = new Item(
                    intent.getStringExtra("NOME"),
                    intent.getStringExtra("CATEGORIA"),
                    intent.getStringExtra("ESTADO"),
                    intent.getBooleanExtra("EMPESTAVEL", false),
                    intent.getStringExtra("DESCRICAO")
            );
            item.setId(intent.getIntExtra("ITEM_ID", -1));
            preencherCampos();
            setTitle(R.string.titulo_editar_item);
        } else {
            setTitle(R.string.titulo_novo_item);
        }
    }

    private void preencherCampos() {
        editNomeItem.setText(item.getNome());
        editDescricao.setText(item.getDescricao());
        checkEmprestavel.setChecked(item.isEmprestavel());

        ArrayAdapter<CharSequence> adapter = (ArrayAdapter<CharSequence>) spinnerCategoria.getAdapter();
        int position = adapter.getPosition(item.getCategoria());
        if (position >= 0) {
            spinnerCategoria.setSelection(position);
        }

        if (item.getEstado().equals(getString(R.string.estado_novo)) || item.getEstado().equals("Novo") || item.getEstado().equals("New")) {
            radioGroupEstado.check(R.id.radioNovo);
        } else if (item.getEstado().equals(getString(R.string.estado_usado)) || item.getEstado().equals("Usado em bom estado") || item.getEstado().equals("Used in good condition")) {
            radioGroupEstado.check(R.id.radioUsado);
        } else if (item.getEstado().equals(getString(R.string.estado_precario)) || item.getEstado().equals("Precisa de reparos") || item.getEstado().equals("Needs repairs")) {
            radioGroupEstado.check(R.id.radioPrecario);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_cadastro, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_salvar) {
            if (validarFormulario()) {
                salvarItem();
            }
            return true;
        } else if (item.getItemId() == R.id.menu_limpar) {
            limparFormulario();
            return true;
        } else if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void limparFormulario() {
        editNomeItem.setText("");
        editDescricao.setText("");
        spinnerCategoria.setSelection(0);
        radioGroupEstado.clearCheck();
        checkEmprestavel.setChecked(false);
        editNomeItem.requestFocus();
        Toast.makeText(this, R.string.formulario_limpo, Toast.LENGTH_SHORT).show();
    }

    private boolean validarFormulario() {
        String nome = editNomeItem.getText().toString().trim();
        if (nome.isEmpty()) {
            Toast.makeText(this, R.string.erro_nome_vazio, Toast.LENGTH_SHORT).show();
            editNomeItem.requestFocus();
            return false;
        }

        if (spinnerCategoria.getSelectedItemPosition() == 0) {
            Toast.makeText(this, R.string.erro_categoria_vazia, Toast.LENGTH_SHORT).show();
            return false;
        }

        if (radioGroupEstado.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, R.string.erro_estado_vazio, Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    private void salvarItem() {
        String nome = editNomeItem.getText().toString().trim();
        String categoria = spinnerCategoria.getSelectedItem().toString();

        int selectedRadioId = radioGroupEstado.getCheckedRadioButtonId();
        String estado;
        if (selectedRadioId == R.id.radioNovo) {
            estado = getString(R.string.estado_novo);
        } else if (selectedRadioId == R.id.radioUsado) {
            estado = getString(R.string.estado_usado);
        } else {
            estado = getString(R.string.estado_precario);
        }

        boolean emprestavel = checkEmprestavel.isChecked();
        String descricao = editDescricao.getText().toString().trim();

        if (modoEdicao) {
            item.setNome(nome);
            item.setCategoria(categoria);
            item.setEstado(estado);
            item.setEmprestavel(emprestavel);
            item.setDescricao(descricao);
            item.setDataModificacao(new Date());
            itemViewModel.update(item);
            Toast.makeText(this, R.string.item_atualizado, Toast.LENGTH_SHORT).show();
        } else {
            Item novoItem = new Item(nome, categoria, estado, emprestavel, descricao);
            itemViewModel.insert(novoItem);
            Toast.makeText(this, R.string.item_adicionado, Toast.LENGTH_SHORT).show();
        }

        setResult(RESULT_OK);
        finish();
    }
}