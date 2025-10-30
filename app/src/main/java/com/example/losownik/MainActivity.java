package com.example.losownik;

import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Zbiur> Lista = new ArrayList<>();

    private TextView liczba;
    private ImageButton plus1;
    private ImageButton minus1;
    private Button losuj;

    private int aktualnaLiczba = 0;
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
        liczba = findViewById(R.id.liczba);
        plus1 = findViewById(R.id.plus1);
        minus1 = findViewById(R.id.minus1);
        losuj = findViewById(R.id.losuj);

        if(savedInstanceState != null){
            aktualnaLiczba = savedInstanceState.getInt("aktualnaLiczba");
            liczba.setText(""+aktualnaLiczba);
        }

        Lista.add(new Zbiur(
            1
        ));
        Lista.add(new Zbiur(
                2
        ));
        Lista.add(new Zbiur(
                3
        ));
        Lista.add(new Zbiur(
                4
        ));
        Lista.add(new Zbiur(
                5
        ));
        Lista.add(new Zbiur(
                6
        ));
        Lista.add(new Zbiur(
                7
        ));
        Lista.add(new Zbiur(
                8
        ));
        Lista.add(new Zbiur(
                9
        ));
        Lista.add(new Zbiur(
                10
        ));

        losuj.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        Random random = new Random();
                        int r = random.nextInt(10)+1;
                        aktualnaLiczba = r;
                        ustawianie(aktualnaLiczba);
                    }
                }
        );
        plus1.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if(aktualnaLiczba!=10) {
                            aktualnaLiczba++;
                        }
                        ustawianie(aktualnaLiczba);
                    }
                }
        );
        minus1.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if(aktualnaLiczba!=1){
                            aktualnaLiczba--;
                        }
                        ustawianie(aktualnaLiczba);
                    }
                }
        );

    }
    public void ustawianie(int aktualnaLiczba){
        liczba.setText(""+aktualnaLiczba);
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("aktualnaLiczba" , aktualnaLiczba);
    }
}