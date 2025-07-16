// Hoang Tran Tran - N01613506
package hoangtran.tran.n01613506.ht;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
public class HoangTranSplash extends AppCompatActivity  {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(HoangTranSplash.this, TranActivity9.class);
            startActivity(intent);
            finish();
        }, 3000);
    }
}
