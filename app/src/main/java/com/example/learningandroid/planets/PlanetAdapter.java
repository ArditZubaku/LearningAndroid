package com.example.learningandroid.planets;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.learningandroid.R;

import java.util.ArrayList;

public class PlanetAdapter extends ArrayAdapter<PlanetModel> {
  private final Context context;

  public PlanetAdapter(ArrayList<PlanetModel> planets, Context context) {
    super(context, R.layout.planets_list_layout, planets);
    this.context = context;
  }

  private static class ViewHolder {
    TextView planetName;
    TextView planetDescription;
    ImageView planetImageView;
  }

  @NonNull
  @Override
  public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
    PlanetModel planet = getItem(position);
    ViewHolder viewHolder;

    if (convertView == null) {
      viewHolder = new ViewHolder();
      convertView =
          LayoutInflater.from(context).inflate(R.layout.planets_list_layout, parent, false);
      viewHolder.planetName = convertView.findViewById(R.id.planetName);
      viewHolder.planetDescription = convertView.findViewById(R.id.planetDescription);
      viewHolder.planetImageView = convertView.findViewById(R.id.planetImageView);
      convertView.setTag(viewHolder);
    } else {
      viewHolder = (ViewHolder) convertView.getTag();
    }

    assert planet != null;
    viewHolder.planetName.setText(planet.getName());
    viewHolder.planetDescription.setText(planet.getDescription());
    viewHolder.planetImageView.setImageResource(planet.getImage());

    return convertView;
  }
}
