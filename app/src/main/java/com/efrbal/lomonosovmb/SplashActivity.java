package com.efrbal.lomonosovmb;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {
    private static final int SPLASH_DELAY = 3000;
    private static final String TAG = "SplashActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Устанавливаем тему ПЕРЕД super.onCreate()
        setTheme(R.style.SplashTheme);
        super.onCreate(savedInstanceState);

        Log.d(TAG, "SplashActivity started");

        // Загружаем разметку с картинкой
        loadSplashWithImage();

        setupNavigation();
    }

    private void loadSplashWithImage() {
        try {
            // Загружаем нормальную разметку с картинкой
            setContentView(R.layout.activity_splash);
            Log.d(TAG, "Splash layout with image loaded successfully");

            // Проверяем что картинка загрузилась
            ImageView splashLogo = findViewById(R.id.iv_splash_logo);
            if (splashLogo != null && splashLogo.getDrawable() == null) {
                Log.w(TAG, "Image failed to load");
                // Теперь просто логируем ошибку, но не показываем текст
            }

        } catch (Exception e) {
            Log.e(TAG, "Error loading splash with image: " + e.getMessage());
            // В случае ошибки просто завершаем активность и переходим к MainActivity
            goToMainActivity();
        }
    }

    private void setupNavigation() {
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            goToMainActivity();
        }, SPLASH_DELAY);
    }

    private void goToMainActivity() {
        try {
            Intent intent = new Intent(SplashActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
            Log.d(TAG, "Navigated to MainActivity");
        } catch (Exception e) {
            Log.e(TAG, "Error starting MainActivity: " + e.getMessage());
            finish();
        }
    }
}