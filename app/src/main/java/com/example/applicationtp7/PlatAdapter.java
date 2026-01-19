package com.example.applicationtp7;

import android.content.Context;          // C'était l'erreur principale !
import android.view.LayoutInflater;      // Ajouté
import android.view.View;                // Ajouté
import android.view.ViewGroup;           // Ajouté
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;

public class PlatAdapter extends ArrayAdapter<Plat> {

    // Constructeur corrigé
    public PlatAdapter(Context context, ArrayList<Plat> plats) {
        super(context, 0, plats);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        // 1. Récupération de l'objet Plat
        Plat plat = getItem(position);

        // 2. Création de la vue si elle n'existe pas
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_plat, parent, false);
        }

        // 3. Liaison avec les éléments du XML (item_plat.xml)
        TextView tvNom = convertView.findViewById(R.id.tvNomPlat);
        TextView tvPrix = convertView.findViewById(R.id.tvPrixPlat);
        ImageView imgPlat = convertView.findViewById(R.id.imgPlat);

        // 4. Remplissage des données
        if (plat != null) {
            tvNom.setText(plat.getNom());
            tvPrix.setText(plat.getPrix());

            // Affichage de l'image correspondante
            imgPlat.setImageResource(plat.getImageResId());
        }

        return convertView;
    }
}