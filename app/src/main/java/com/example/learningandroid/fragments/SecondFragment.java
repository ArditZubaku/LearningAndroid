package com.example.learningandroid.fragments;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import com.example.learningandroid.R;

public class SecondFragment extends Fragment {

  @Nullable
  @Override
  public View onCreateView(
      @NonNull LayoutInflater inflater,
      @Nullable ViewGroup container,
      @Nullable Bundle savedInstanceState) {
    View view = inflater.inflate(R.layout.fragment_second, container, false);
    Button button = view.findViewById(R.id.secondFragmentButton);

    button.setOnClickListener(
        v ->
            Toast.makeText(getActivity(), "Good bye from Second Fragment", Toast.LENGTH_SHORT)
                .show());

    return view;
  }
}
