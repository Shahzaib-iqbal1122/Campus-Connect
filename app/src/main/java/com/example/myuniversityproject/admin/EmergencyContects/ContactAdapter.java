package com.example.myuniversityproject.admin.EmergencyContects;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.admin.AcdemicSchdule.showallAcademic.AcademicModelClass;

import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ContactViewHolder> {

    private List<EmergencyContactModel> contactList;

    public ContactAdapter(List<EmergencyContactModel> contactList) {
        this.contactList = contactList;
    }

    @NonNull
    @Override
    public ContactViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_contect_for_admin, parent, false);
        return new ContactViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContactViewHolder holder, int position) {
        EmergencyContactModel contact = contactList.get(position);
        holder.idTextView.setText("ID: " + contact.getId());
        holder.categoryTextView.setText("Category: " + contact.getCategory());
        holder.nameTextView.setText("Name: " + contact.getTitle());
        holder.phoneTextView.setText("Phone: " + contact.getNumber());
    }

    @Override
    public int getItemCount() {
        return contactList.size();
    }

    public static class ContactViewHolder extends RecyclerView.ViewHolder {
        TextView idTextView, categoryTextView, nameTextView, phoneTextView;

        public ContactViewHolder(@NonNull View itemView) {
            super(itemView);
            idTextView = itemView.findViewById(R.id.textViewId);
            categoryTextView = itemView.findViewById(R.id.textViewCategory);
            nameTextView = itemView.findViewById(R.id.textViewName);
            phoneTextView = itemView.findViewById(R.id.textViewPhone);
        }
    }
    public void filterList(List<EmergencyContactModel> filteredList) {
        contactList = filteredList;
        notifyDataSetChanged();
    }
}
