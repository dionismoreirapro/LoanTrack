package br.com.example.loantrack;

import android.app.Application;
import android.content.Context;

public class LoanTrackApp extends Application {
    private static Context context;

    @Override
    public void onCreate() {
        super.onCreate();
        context = getApplicationContext();
    }

    public static Context getContext() {
        return context;
    }
}