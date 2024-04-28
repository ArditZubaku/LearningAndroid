package com.example.learningandroid.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.example.learningandroid.R;

public class MyCustomAdapter extends BaseAdapter {
  private final Context context;
  private final String[] items;

  public MyCustomAdapter(Context context, String[] items) {
    this.context = context;
    this.items = items;
  }

  @Override
  public int getCount() {
    return items.length;
  }

  @Override
  public Object getItem(int position) {
    return items[position];
  }

  @Override
  public long getItemId(int position) {
    return position;
  }

  @Override
  public View getView(int position, View convertView, ViewGroup parent) {
    // Display the item at the specified position
    // convertView is the view that was previously created and can be reused
    // parent is the parent view that this view will be attached to
    ViewHolder viewHolder;

    if (convertView == null) {
      // Means it has scrolled off the screen
      // Create a new view
      viewHolder = new ViewHolder();
      convertView = LayoutInflater.from(context).inflate(R.layout.my_list_item, parent, false);
      viewHolder.textView = convertView.findViewById(R.id.myTextView);
      convertView.setTag(viewHolder);
    } else {
      // Reuse the view
      viewHolder = (ViewHolder) convertView.getTag();
    }

    // Set the data to the view
    viewHolder.textView.setText(items[position]);

    return convertView;
  }

  // ViewHolder pattern
  static class ViewHolder {
    // Declare the views that you want to display in the list
    // Holds references to the views within an item layout
    TextView textView;
  }
}
