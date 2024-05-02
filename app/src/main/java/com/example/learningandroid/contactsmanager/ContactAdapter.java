package com.example.learningandroid.contactsmanager;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.example.learningandroid.R;
import com.example.learningandroid.databinding.ContactListItemBinding;
import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {

  private List<Contact> contacts;

  public ContactAdapter(List<Contact> contacts) {
    this.contacts = contacts;
  }

  @SuppressLint("NotifyDataSetChanged")
  public void setContacts(List<Contact> contacts) {
    this.contacts = contacts;
    notifyDataSetChanged();
  }

  public List<Contact> getContacts() {
    return contacts;
  }

  @NonNull
  @Override
  public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    ContactListItemBinding itemBinding =
        DataBindingUtil.inflate(
            LayoutInflater.from(parent.getContext()), R.layout.contact_list_item, parent, false);

    return new ContactViewHolder(itemBinding);
  }

  @Override
  public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
    holder.itemBinding.setContact(contacts.get(position));
  }

  @Override
  public int getItemCount() {
    return contacts.size();
  }

  public static class ContactViewHolder extends RecyclerView.ViewHolder {
    private final ContactListItemBinding itemBinding;

    public ContactViewHolder(@NonNull ContactListItemBinding itemBinding) {
      super(itemBinding.getRoot());
      this.itemBinding = itemBinding;
    }
  }
}
