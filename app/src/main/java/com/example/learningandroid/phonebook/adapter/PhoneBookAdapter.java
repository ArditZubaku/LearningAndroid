package com.example.learningandroid.phonebook.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.example.learningandroid.R;
import com.example.learningandroid.databinding.PhonebookItemCardBinding;
import com.example.learningandroid.phonebook.models.User;
import java.util.ArrayList;

public class PhoneBookAdapter extends RecyclerView.Adapter<PhoneBookAdapter.UserViewHolder> {
  private final ArrayList<User> userArrayList;

  public PhoneBookAdapter(ArrayList<User> userArrayList) {
    // If you want to display any toast message you need the context
    this.userArrayList = userArrayList;
  }

  @NonNull
  @Override
  public UserViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    // Initializes the ViewHolder and inflates the Item layout

    PhonebookItemCardBinding itemCardBinding =
        DataBindingUtil.inflate(
            LayoutInflater.from(parent.getContext()), R.layout.phonebook_item_card, parent, false);

    return new UserViewHolder(itemCardBinding);
  }

  @Override
  public void onBindViewHolder(@NonNull UserViewHolder holder, int position) {
    // Binds data to an existing ViewHolder
    // Populates the Views in the ViewHolder with data from the dataset

    User currentUser = userArrayList.get(position);
    holder.binding.setUser(currentUser);
  }

  @Override
  public int getItemCount() {
    return userArrayList.size();
  }

  // View Holder: cache references to the
  // individual views withing an item layout
  // of a RecyclerView list or grid.
  // So you don't have to call findViewById for each item when scrolling,
  // which can be resource intensive and slow.
  public static class UserViewHolder extends RecyclerView.ViewHolder {
    private final PhonebookItemCardBinding binding;

    public UserViewHolder(PhonebookItemCardBinding itemCardBinding) {
      super(itemCardBinding.getRoot());
      this.binding = itemCardBinding;

      // Handling click events on the RecyclerView items
      itemCardBinding
          .getRoot()
          .setOnClickListener(
              v -> {
                // Getting the clicked item position
                int position = getAbsoluteAdapterPosition();
              });
    }
  }
}
