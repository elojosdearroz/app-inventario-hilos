package com.example.appinventario;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private ImageView ivCuerpo, ivCasco, ivPecho, ivGuantes, ivPantalon, ivBotas;
    private Button btnCasco, btnPecho, btnGuantes, btnPantalon, btnBotas;
    private ProgressBar prbCasco, prbPecho, prbGuantes, prbPantalon, prbBotas;
    private Handler handler = new Handler(Looper.getMainLooper());
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        inicializarComponentes();
        ponerPrenda(btnCasco, ivCasco, prbCasco);
        ponerPrenda(btnPecho, ivPecho, prbPecho);
        ponerPrenda(btnGuantes, ivGuantes, prbGuantes);
        ponerPrenda(btnPantalon, ivPantalon, prbPantalon);
        ponerPrenda(btnBotas, ivBotas, prbBotas);

    }

    private void ponerPrenda(Button btn, ImageView prenda, ProgressBar progressBar){
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                btn.setEnabled(false);
                Thread thread = new Thread(){
                    @Override
                    public void run() {
                        try{
                            for(int i = 0; i <= 100; i++){
                                progressBar.setProgress(i);
                                Thread.sleep(10);
                            }
                            handler.post(new Runnable() {
                                @Override
                                public void run() {
                                    progressBar.setProgress(100);
                                    if(prenda.getVisibility() == View.VISIBLE){
                                        prenda.setVisibility(View.INVISIBLE);
                                    }
                                    else{
                                        prenda.setVisibility(View.VISIBLE);
                                    }
                                    btn.setEnabled(true);
                                }
                            });
                        }catch (InterruptedException e){
                            e.printStackTrace();
                        };
                    }
                };
                thread.start();
            }
        });
    }
    private void inicializarComponentes(){
        ivCuerpo = findViewById(R.id.ivCuerpo);
        ivCasco = findViewById(R.id.ivCasco);
        ivPecho = findViewById(R.id.ivPecho);
        ivGuantes = findViewById(R.id.ivGuantes);
        ivPantalon = findViewById(R.id.ivPantalon);
        ivBotas = findViewById(R.id.ivBotas);

        btnCasco = findViewById(R.id.btnCasco);
        btnPecho = findViewById(R.id.btnPecho);
        btnGuantes = findViewById(R.id.btnGuantes);
        btnPantalon = findViewById(R.id.btnPantalon);
        btnBotas = findViewById(R.id.btnBotas);

        prbCasco = findViewById(R.id.prbCasco);
        prbPecho = findViewById(R.id.prbPecho);
        prbGuantes = findViewById(R.id.prbGuantes);
        prbPantalon = findViewById(R.id.prbPantalon);
        prbBotas = findViewById(R.id.prbBotas);
    }
}