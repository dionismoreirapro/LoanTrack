package br.com.example.loantrack;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferenciasManager {

    private static final String PREF_NAME = "LoanTrackPrefs";
    private static final String KEY_ORDENACAO = "ordenacao";
    private static final String KEY_SUGESTOES = "sugestoes";
    private static final String KEY_MODO_NOTURNO = "modo_noturno";
    private static final String KEY_DESTAQUES = "destaques";

    private SharedPreferences sharedPreferences;

    public PreferenciasManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public void salvarOrdenacao(int tipoOrdenacao) {
        sharedPreferences.edit().putInt(KEY_ORDENACAO, tipoOrdenacao).apply();
    }

    public int getOrdenacao() {
        return sharedPreferences.getInt(KEY_ORDENACAO, 0);
    }

    public void salvarSugestoes(boolean ativar) {
        sharedPreferences.edit().putBoolean(KEY_SUGESTOES, ativar).apply();
    }

    public boolean getSugestoes() {
        return sharedPreferences.getBoolean(KEY_SUGESTOES, true);
    }

    public void salvarModoNoturno(boolean ativar) {
        sharedPreferences.edit().putBoolean(KEY_MODO_NOTURNO, ativar).apply();
    }

    public boolean getModoNoturno() {
        return sharedPreferences.getBoolean(KEY_MODO_NOTURNO, false);
    }

    public void salvarDestaques(boolean ativar) {
        sharedPreferences.edit().putBoolean(KEY_DESTAQUES, ativar).apply();
    }

    public boolean getDestaques() {
        return sharedPreferences.getBoolean(KEY_DESTAQUES, true);
    }

    public void restaurarPadroes() {
        sharedPreferences.edit()
                .putInt(KEY_ORDENACAO, 0)
                .putBoolean(KEY_SUGESTOES, true)
                .putBoolean(KEY_MODO_NOTURNO, false)
                .putBoolean(KEY_DESTAQUES, true)
                .apply();
    }
}