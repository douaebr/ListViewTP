package com.example.listviewv1;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    ListView maListViewPerso;
    ArrayList<HashMap<String, String>> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        maListViewPerso = findViewById(R.id.listviewperso);

        list = new ArrayList<>();
        HashMap<String, String> map;

        // Ajout des items
        map = new HashMap<>();
        map.put("titre", "Microsoft Word");
        map.put("description", "Logiciel de traitement de texte");
        map.put("img", String.valueOf(R.drawable.word));
        list.add(map);

        map = new HashMap<>();
        map.put("titre", "Microsoft Excel");
        map.put("description", "Tableur puissant pour les calculs");
        map.put("img", String.valueOf(R.drawable.excel));
        list.add(map);

        map = new HashMap<>();
        map.put("titre", "Microsoft PowerPoint");
        map.put("description", "Création de présentations");
        map.put("img", String.valueOf(R.drawable.ppt));
        list.add(map);

        map = new HashMap<>();
        map.put("titre", "Microsoft Outlook");
        map.put("description", "Gestion des mails et calendrier");
        map.put("img", String.valueOf(R.drawable.outlook));
        list.add(map);

        // Liaison des données avec SimpleAdapter
        SimpleAdapter adapter = new SimpleAdapter(
                this,
                list,
                R.layout.affichageitem,
                new String[]{"img", "titre", "description"},
                new int[]{R.id.img, R.id.titre, R.id.description}
        );
        maListViewPerso.setAdapter(adapter);

        // Gestion des clics sur les items
        maListViewPerso.setOnItemClickListener((parent, view, position, id) -> {
            HashMap<String, String> item = (HashMap<String, String>) maListViewPerso.getItemAtPosition(position);
            String titre = item.get("titre");

            // Créer un TextView pour le message dans le pop-up
            final TextView dialogMessage = new TextView(MainActivity.this);
            dialogMessage.setPadding(50, 50, 50, 50);
            dialogMessage.setTextSize(16f);
            dialogMessage.setText("Utilisez-vous " + titre + " ?");

            // Créer le pop-up avec Oui et Non
            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setTitle("Confirmation")
                    .setView(dialogMessage)
                    .setPositiveButton("Oui", null)
                    .setNegativeButton("Non", null);

            final AlertDialog dialog = builder.create();
            dialog.show();

            // Redéfinir les actions des boutons pour changer le texte dans la même fenêtre
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
                dialogMessage.setText("Vous utilisez " + titre);
                dialog.getButton(AlertDialog.BUTTON_POSITIVE).setEnabled(false);
                dialog.getButton(AlertDialog.BUTTON_NEGATIVE).setEnabled(false);
            });

            dialog.getButton(AlertDialog.BUTTON_NEGATIVE).setOnClickListener(v -> {
                dialogMessage.setText("Vous n'utilisez pas " + titre);
                dialog.getButton(AlertDialog.BUTTON_POSITIVE).setEnabled(false);
                dialog.getButton(AlertDialog.BUTTON_NEGATIVE).setEnabled(false);
            });
        });
    }
}
