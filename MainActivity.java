package dev.end.listakartk;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

import dev.end.listakartk.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;
    ArrayList<Ksiazka> ksiazki;
    ArrayAdapter<Ksiazka> ksiazkaArrayAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ksiazki = new ArrayList<>();
        ksiazki.add(new Ksiazka("Solaris","Stanisław Lem",200,60,true));
        ksiazki.add(new Ksiazka("Dzienniki Gwiazdowe","Stanisław Lem",400,80,false));
        ksiazki.add(new Ksiazka("Kongres Futurologiczny","Stanisław Lem",300,60,false));
        ksiazkaArrayAdapter= new ArrayAdapter<Ksiazka>(this, android.R.layout.simple_list_item_1,ksiazki);
        binding.list.setAdapter(ksiazkaArrayAdapter);
        binding.dodaj.setOnClickListener(v -> {
            if (!binding.tytul.getText().toString().equals("")&&!binding.autor.getText().toString().equals("")&&!binding.strony.getText().toString().equals("")&&!binding.cena.getText().toString().equals(""))
            {
                int cena = Integer.parseInt(binding.cena.getText().toString());
                int strony = Integer.parseInt(binding.strony.getText().toString());
                ksiazki.add(new Ksiazka(binding.tytul.getText().toString(),binding.autor.getText().toString(),strony,cena,binding.promocja.isChecked()));
                ksiazkaArrayAdapter.notifyDataSetChanged();
            }
        });
        binding.list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                ksiazki.get(position).setwPromocji();
                ksiazkaArrayAdapter.notifyDataSetChanged();
            }
        });
    }
}