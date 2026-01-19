package com.example.applicationtp7;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ImageButton;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MenuActivity extends AppCompatActivity {

    TextView tvBienvenue;
    ListView listViewMenu;
    ImageButton btnQuitter;
    ArrayList<Plat> listePlats = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        // Liaison des vues
        tvBienvenue = findViewById(R.id.tvBienvenue);
        listViewMenu = findViewById(R.id.listViewMenu);
        btnQuitter = findViewById(R.id.btnQuitter);

        // Récupération du nom depuis LoginActivity
        String nomClient = getIntent().getStringExtra("username");
        tvBienvenue.setText("Bienvenue " + nomClient);


        listePlats.add(new Plat("Burger Maison", "50 DH", R.drawable.burgermaison));
        listePlats.add(new Plat("Couscous", "60 DH", R.drawable.couscous));
        listePlats.add(new Plat("Pizza Royale", "40 DH", R.drawable.pizza));
        listePlats.add(new Plat("Salade César", "30 DH", R.drawable.salade));
        listePlats.add(new Plat("Jus d'Orange", "15 DH", R.drawable.jus));

        PlatAdapter adapter = new PlatAdapter(this, listePlats);
        listViewMenu.setAdapter(adapter);

        // Bouton Quitter
        btnQuitter.setOnClickListener(v -> {
            new AlertDialog.Builder(MenuActivity.this)
                    .setTitle("Déconnexion")
                    .setMessage("Monsieur/Madame " + nomClient + ", voulez-vous quitter ?")
                    .setPositiveButton("Oui", (dialog, which) -> finish())
                    .setNegativeButton("Non", null)
                    .show();
        });
    }



    @Override
    protected void onStart() {
        super.onStart();
        Toast.makeText(this, "Application visible", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Toast.makeText(this, "Prêt à commander !", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        Toast.makeText(this, "Pause...", Toast.LENGTH_SHORT).show();
        Log.d("CYCLE_VIE", "onPause: Application en pause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("CYCLE_VIE", "onStop: Application en arrière-plan");
    }

    @Override
    protected void onRestart() {
        super.onRestart();

        new AlertDialog.Builder(this)
                .setTitle("Retour")
                .setMessage("Voulez-vous continuer ?")
                .setPositiveButton("Oui", null)
                .setNegativeButton("Quitter", (dialog, which) -> finish())
                .show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("CYCLE_VIE", "Fermeture définitive.");
    }
}