package com.example.applications;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    ListView listView;

    // Noms affichés dans la ListView
    String[] apps = {
            "Périmètre", "Devise", "Etudiant", "Consommation en corburrant",
            "Convertion du température", "Informations d'étudiant", "Calculatrice",
            "ListView1", "ListView2", "SMS", "ActionBar", "PopupMenu", "Number Picker"
    };

    // Packages réels des applications
    String[] packageNames = {
            "com.example.perimetre",
            "com.example.devise",
            "com.example.personne",
            "com.example.consommation",
            "com.example.conversion",
            "com.example.studentappinfo",
            "com.example.calculatrice",
            "com.example.items",
            "com.example.icones1",
            "com.example.sms",
            "com.example.menus",
            "com.example.popup",
            "com.example.numberpicker"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);

        // Adapter pour afficher les noms
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                apps
        );

        listView.setAdapter(adapter);

        // Lorsqu'on clique sur une application
        listView.setOnItemClickListener((parent, view, position, id) -> {

            String packageName = packageNames[position];
            Toast.makeText(this, packageName, Toast.LENGTH_SHORT).show();


            // Chercher l'application installée
            Intent launchIntent = getPackageManager().getLaunchIntentForPackage(packageName);

            if (launchIntent != null) {
                startActivity(launchIntent);
            } else {
                Toast.makeText(this, "Application non installée ou non lançable", Toast.LENGTH_SHORT).show();
            }

        });
    }
}
