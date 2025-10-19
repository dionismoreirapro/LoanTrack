package br.com.example.loantrack;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import java.util.Date;

@Entity(tableName = "itens")
public class Item {
    @PrimaryKey(autoGenerate = true)
    private int id;

    private String nome;
    private String categoria;
    private String estado;
    private boolean emprestavel;
    private String descricao;

    @TypeConverters({DateConverter.class})
    private Date dataCriacao;

    @TypeConverters({DateConverter.class})
    private Date dataModificacao;

    public Item(String nome, String categoria, String estado, boolean emprestavel, String descricao) {
        this.nome = nome;
        this.categoria = categoria;
        this.estado = estado;
        this.emprestavel = emprestavel;
        this.descricao = descricao;
        this.dataCriacao = new Date();
        this.dataModificacao = new Date();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public boolean isEmprestavel() { return emprestavel; }
    public void setEmprestavel(boolean emprestavel) { this.emprestavel = emprestavel; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public Date getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(Date dataCriacao) { this.dataCriacao = dataCriacao; }

    public Date getDataModificacao() { return dataModificacao; }
    public void setDataModificacao(Date dataModificacao) { this.dataModificacao = dataModificacao; }

    @Override
    public String toString() {
        return nome + " (" + categoria + ") - " + estado;
    }
}