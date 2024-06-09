package com.example.learningandroid.navigation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import com.example.learningandroid.R;

public class SecondDestinationFragment extends Fragment {

  public SecondDestinationFragment() {
    // Required empty public constructor
  }

  @Override
  public View onCreateView(
      LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
    // Inflate the layout for this fragment
    View view = inflater.inflate(R.layout.fragment_second_destination, container, false);

    Button buttonGoBack = view.findViewById(R.id.secondDestinationFragmentButton);
    buttonGoBack.setOnClickListener(
        v ->
            Navigation.findNavController(view)
                .navigate(R.id.action_secondDestinationFragment_to_firstDestinationFragment));
    return view;
  }
}
