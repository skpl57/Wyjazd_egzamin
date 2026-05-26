package com.example.wakacjekartkowka;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private TextView kosztText;
    private ArrayAdapter<Wyjazd> wyjazdArrayAdapter;
    private final ArrayList<Wyjazd> wyjazdArrayList = new ArrayList<>();
    private int koszt;
    private int maxKoszt = 13000;

    private Spinner miesiacWyjazdu;
    private Spinner miesiacPrzyjazdu;

    private EditText dzienWyjazdu;
    private EditText dzienPrzyjazdu;

    private final ArrayList<Integer> zajeteDniLipiec = new ArrayList<>();
    private final ArrayList<Integer> zajeteDniSierpien = new ArrayList<>();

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

        kosztText = findViewById(R.id.kosztText);

        ListView listView = findViewById(R.id.listView);
        wyjazdArrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, wyjazdArrayList);
        listView.setAdapter(wyjazdArrayAdapter);


        Button dodajBtn = findViewById(R.id.dodajBtn);
        EditText nazwaWyjazdu = findViewById(R.id.nazwaWyjazduText);
        EditText miejsceWyjazdu = findViewById(R.id.gdzieText);
        SeekBar kosztSeek = findViewById(R.id.kosztSeek);
        kosztSeek.setMax(maxKoszt);
        miesiacWyjazdu = findViewById(R.id.spinnerGo);
        miesiacPrzyjazdu = findViewById(R.id.spinnerBack);

        dzienWyjazdu = findViewById(R.id.wyjazdText);
        dzienPrzyjazdu = findViewById(R.id.przyjazdText);

        dodajBtn.setOnClickListener(
                v -> {
                    if(!sprawdzanieDat()){
                        Toast.makeText(this, "Zła data wyjazdu! 😔", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    if(!sprawdzanieCzyMoznaWyjechac()){
                        Toast.makeText(this, "Istnieje wyjazd w tym czasie 😔", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    wyjazdArrayList.add(new Wyjazd(
                            nazwaWyjazdu.getText().toString(),
                            miejsceWyjazdu.getText().toString(),
                            koszt,
                            miesiacWyjazdu.getSelectedItem().toString(),
                            miesiacPrzyjazdu.getSelectedItem().toString(),
                            Integer.parseInt(dzienWyjazdu.getText().toString()),
                            Integer.parseInt(dzienPrzyjazdu.getText().toString())
                    ));

                    maxKoszt -= koszt;
                    kosztSeek.setMax(maxKoszt);
                    wyjazdArrayAdapter.notifyDataSetChanged();
                    dodajZajeteDni();
                }
        );
        kosztSeek.setOnSeekBarChangeListener(
                new SeekBar.OnSeekBarChangeListener() {
                    @Override
                    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                        koszt = i;
                        kosztText.setText("Koszt: " + koszt + "zł");
                    }
                    @Override
                    public void onStartTrackingTouch(SeekBar seekBar) {

                    }
                    @Override
                    public void onStopTrackingTouch(SeekBar seekBar) {

                    }
                }
        );
    }
    private boolean sprawdzanieDat(){
        String miesiac_przyjazdu = miesiacPrzyjazdu.getSelectedItem().toString();
        String miesiac_wyjazdu = miesiacWyjazdu.getSelectedItem().toString();
        int dzien_przyjazdu = Integer.parseInt(dzienPrzyjazdu.getText().toString());
        int dzien_wyjazdu = Integer.parseInt(dzienWyjazdu.getText().toString());

        if(miesiac_wyjazdu.equals("Sierpień") && !miesiac_przyjazdu.equals(miesiac_wyjazdu)) return false;
        else if(dzien_wyjazdu <= dzien_przyjazdu) return true;
        else return miesiac_wyjazdu.equals("Lipiec") && !miesiac_przyjazdu.equals(miesiac_wyjazdu);
    }
    private boolean sprawdzanieCzyMoznaWyjechac(){
        String miesiac_przyjazdu = miesiacPrzyjazdu.getSelectedItem().toString();
        String miesiac_wyjazdu = miesiacWyjazdu.getSelectedItem().toString();
        int dzien_przyjazdu = Integer.parseInt(dzienPrzyjazdu.getText().toString());
        int dzien_wyjazdu = Integer.parseInt(dzienWyjazdu.getText().toString());

        if(miesiac_wyjazdu.equals("Lipiec") && !miesiac_przyjazdu.equals(miesiac_wyjazdu)){
            for(int i = dzien_wyjazdu; i <= 31; i++){
                if(zajeteDniLipiec.contains(i)) return false;
            }
            for(int i = 1; i <= dzien_przyjazdu; i++){
                if(zajeteDniSierpien.contains(i)) return false;
            }
        }
        else if(miesiac_wyjazdu.equals("Lipiec")) {
            for(int i = dzien_wyjazdu; i <= dzien_przyjazdu; i++){
                if(zajeteDniLipiec.contains(i)) return false;
            }
        }
        else if(miesiac_wyjazdu.equals("Sierpień")){
            for(int i = dzien_wyjazdu; i <= dzien_przyjazdu; i++){
                if(zajeteDniSierpien.contains(i)) return false;
            }
        }
        return true;
    }

    private void dodajZajeteDni(){
        String miesiac_przyjazdu = miesiacPrzyjazdu.getSelectedItem().toString();
        String miesiac_wyjazdu = miesiacWyjazdu.getSelectedItem().toString();
        int dzien_przyjazdu = Integer.parseInt(dzienPrzyjazdu.getText().toString());
        int dzien_wyjazdu = Integer.parseInt(dzienWyjazdu.getText().toString());

        if(miesiac_wyjazdu.equals("Lipiec") && !miesiac_przyjazdu.equals(miesiac_wyjazdu)){
            for (int i = dzien_wyjazdu; i <= 31; i++){
                zajeteDniLipiec.add(i);
            }
            for (int i = 1; i <= dzien_przyjazdu; i++){
                zajeteDniSierpien.add(i);
            }
        }
        else if(miesiac_wyjazdu.equals("Lipiec")) {
            for (int i = dzien_wyjazdu; i <= dzien_przyjazdu; i++){
                zajeteDniLipiec.add(i);
            }
        }
        else if(miesiac_wyjazdu.equals("Sierpień")){
            for (int i = dzien_wyjazdu; i <= dzien_przyjazdu; i++){
                zajeteDniSierpien.add(i);
            }
        }
    }
}