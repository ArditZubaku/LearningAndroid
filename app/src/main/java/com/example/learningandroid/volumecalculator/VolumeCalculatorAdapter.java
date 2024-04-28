package com.example.learningandroid.volumecalculator;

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

public class VolumeCalculatorAdapter extends ArrayAdapter<Shape> {
  private final Context context;

  public VolumeCalculatorAdapter(ArrayList<Shape> shapes, Context context) {
    super(context, R.layout.grid_item_layout, shapes);
    this.context = context;
  }

  static class ViewHolder {
    TextView shapeName;
    ImageView shapeImageView;
  }

  @NonNull
  @Override
  public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
    Shape shape = getItem(position);
    ViewHolder viewHolder;
    if (convertView == null) {
      viewHolder = new ViewHolder();
      // Creating a view from the a xml file is called inflating
      convertView = LayoutInflater.from(context).inflate(R.layout.grid_item_layout, parent, false);
      viewHolder.shapeName = convertView.findViewById(R.id.volumeCalculatorTextView);
      viewHolder.shapeImageView = convertView.findViewById(R.id.volumeCalculatorImageView);
      convertView.setTag(viewHolder);
    } else {
      viewHolder = (ViewHolder) convertView.getTag();
    }

    assert shape != null;
    viewHolder.shapeName.setText(shape.getName());
    viewHolder.shapeImageView.setImageResource(shape.getImage());

    return convertView;
  }
}
