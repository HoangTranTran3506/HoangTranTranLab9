// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506.ht;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class HoangTranSplash extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Apply theme before setContentView
        applyTheme();

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            startActivity(new Intent(HoangTranSplash.this, TranActivity9.class));
            finish();
        }, 3000);
    }

    private void applyTheme() {
        SharedPreferences prefs = getSharedPreferences(
                getString(R.string.theme_prefs), MODE_PRIVATE);
        boolean isDarkMode = prefs.getBoolean(
                getString(R.string.dark_mode), false);

        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }
    }
}