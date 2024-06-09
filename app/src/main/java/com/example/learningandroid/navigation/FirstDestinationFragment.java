package com.example.learningandroid.navigation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.example.learningandroid.R;

public class FirstDestinationFragment extends Fragment {

  public FirstDestinationFragment() {
    // Required empty public constructor
  }

  @Override
  public View onCreateView(
      LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
    // Inflate the layout for this fragment
    View view = inflater.inflate(R.layout.fragment_first_destination, container, false);

    Button button = view.findViewById(R.id.firstDestinationFragmentButton);

    // Nav Controller - responsible for swapping fragments in and out
    // Nav Directions - a class that contains the actions that can be taken
    // Nav Graph - a visual representation of the navigation paths in the app
    button.setOnClickListener(
        v ->
            Navigation.findNavController(view)
                .navigate(R.id.action_firstDestinationFragment_to_secondDestinationFragment));

    return view;
  }
}
