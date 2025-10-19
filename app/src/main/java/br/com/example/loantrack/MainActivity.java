package br.com.example.loantrack;

import android.content.Intent;
import android.os.Bundle;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private static final int REQUEST_CODE_CADASTRO = 1;
    private static final int REQUEST_CODE_EDICAO = 2;
    private static final int REQUEST_CODE_CONFIGURACOES = 3;

    private ListView listView;
    private ItemAdapter adapter;
    private ActionMode actionMode;
    private PreferenciasManager preferenciasManager;
    private ItemViewModel itemViewModel;
    private List<Item> itens = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        preferenciasManager = new PreferenciasManager(this);
        aplicarConfiguracoes();

        listView = findViewById(R.id.listView);
        setTitle(R.string.titulo_lista);

        itemViewModel = new ViewModelProvider(this).get(ItemViewModel.class);

        adapter = new ItemAdapter(this, itens);
        adapter.setDestacarEmprestaveis(preferenciasManager.getDestaques());
        listView.setAdapter(adapter);

        observarItens();

        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                if (actionMode != null) {
                    return false;
                }

                actionMode = startActionMode(new ActionMode.Callback() {
                    @Override
                    public boolean onCreateActionMode(ActionMode mode, Menu menu) {
                        mode.getMenuInflater().inflate(R.menu.menu_contextual, menu);
                        mode.setTitle(String.format(getString(R.string.action_mode_titulo), itens.get(position).getNome()));
                        return true;
                    }

                    @Override
                    public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
                        return false;
                    }

                    @Override
                    public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
                        Item itemSelecionado = itens.get(position);
                        if (item.getItemId() == R.id.menu_editar) {
                            abrirEdicao(itemSelecionado);
                            mode.finish();
                            return true;
                        } else if (item.getItemId() == R.id.menu_excluir) {
                            mostrarDialogoConfirmacaoExclusao(itemSelecionado);
                            mode.finish();
                            return true;
                        }
                        return false;
                    }

                    @Override
                    public void onDestroyActionMode(ActionMode mode) {
                        actionMode = null;
                    }
                });
                return true;
            }
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Item itemSelecionado = itens.get(position);
                String mensagem = itemSelecionado.getNome() + " - " +
                        itemSelecionado.getCategoria() + " - " +
                        (itemSelecionado.isEmprestavel() ?
                                getString(R.string.label_emprestavel) :
                                getString(android.R.string.no));
                Toast.makeText(MainActivity.this, mensagem, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void aplicarConfiguracoes() {
        if (preferenciasManager.getModoNoturno()) {
            setTheme(R.style.Theme_LoanTrack_Night);
        }
    }

    private void observarItens() {
        switch (preferenciasManager.getOrdenacao()) {
            case 1:
                itemViewModel.getItensOrderedByName().observe(this, new Observer<List<Item>>() {
                    @Override
                    public void onChanged(List<Item> novosItens) {
                        atualizarLista(novosItens);
                    }
                });
                break;
            case 2:
                itemViewModel.getItensOrderedByCategory().observe(this, new Observer<List<Item>>() {
                    @Override
                    public void onChanged(List<Item> novosItens) {
                        atualizarLista(novosItens);
                    }
                });
                break;
            default:
                itemViewModel.getAllItens().observe(this, new Observer<List<Item>>() {
                    @Override
                    public void onChanged(List<Item> novosItens) {
                        atualizarLista(novosItens);
                    }
                });
                break;
        }
    }

    private void atualizarLista(List<Item> novosItens) {
        itens.clear();
        itens.addAll(novosItens);
        adapter.notifyDataSetChanged();
    }

    private void mostrarDialogoConfirmacaoExclusao(final Item item) {
        AlertDialogHelper.showConfirmationDialog(
                this,
                getString(R.string.confirmar_exclusao_titulo),
                String.format(getString(R.string.confirmar_exclusao_mensagem), item.getNome()),
                getString(android.R.string.yes),
                getString(android.R.string.no),
                new AlertDialogHelper.DialogCallback() {
                    @Override
                    public void onPositiveButtonClicked() {
                        itemViewModel.delete(item);
                        Toast.makeText(MainActivity.this, R.string.item_excluido, Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onNegativeButtonClicked() {
                        Toast.makeText(MainActivity.this, R.string.exclusao_cancelada, Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_adicionar) {
            abrirCadastro();
            return true;
        } else if (item.getItemId() == R.id.menu_configuracoes) {
            abrirConfiguracoes();
            return true;
        } else if (item.getItemId() == R.id.menu_sobre) {
            abrirSobre();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void abrirCadastro() {
        Intent intent = new Intent(this, CadastroItemActivity.class);
        startActivityForResult(intent, REQUEST_CODE_CADASTRO);
    }

    private void abrirEdicao(Item item) {
        Intent intent = new Intent(this, CadastroItemActivity.class);
        intent.putExtra("MODO_EDICAO", true);
        intent.putExtra("ITEM_ID", item.getId());
        intent.putExtra("NOME", item.getNome());
        intent.putExtra("CATEGORIA", item.getCategoria());
        intent.putExtra("ESTADO", item.getEstado());
        intent.putExtra("EMPESTAVEL", item.isEmprestavel());
        intent.putExtra("DESCRICAO", item.getDescricao());
        startActivityForResult(intent, REQUEST_CODE_EDICAO);
    }

    private void abrirSobre() {
        Intent intent = new Intent(this, SobreActivity.class);
        startActivity(intent);
    }

    private void abrirConfiguracoes() {
        Intent intent = new Intent(this, ConfiguracoesActivity.class);
        startActivityForResult(intent, REQUEST_CODE_CONFIGURACOES);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK) {
            if (requestCode == REQUEST_CODE_CONFIGURACOES) {
                aplicarConfiguracoes();
                observarItens();
                adapter.setDestacarEmprestaveis(preferenciasManager.getDestaques());
                recreate();
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.setDestacarEmprestaveis(preferenciasManager.getDestaques());
    }
}