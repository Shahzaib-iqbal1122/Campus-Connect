package com.example.myuniversityproject.admin.Admin.showallAdmin;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.ShowAllNotificationModelClass;

import java.util.List;

public class AdminAdapter extends RecyclerView.Adapter<AdminAdapter.AdminViewHolder> {

    private List<AdminModelClass> adminList;
    private Context context;

    public AdminAdapter(Context context, List<AdminModelClass> adminList) {
        this.context = context;
        this.adminList = adminList;
    }


    @NonNull
    @Override
    public AdminViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_show_all_admin,parent,false);
        return new AdminViewHolder(view);
    }

    @Override
    public void onBindViewHolder( AdminViewHolder holder, int position) {
        AdminModelClass admin = adminList.get(position);

        String AdmiId = "Admin Id: ";
        int admin_id = admin.getId();
        SpannableString AdminIdSpan = new SpannableString(AdmiId + admin_id);
        AdminIdSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, AdmiId.length(), 0);

        String Adminemail = "Admin Email: ";
        String adminEmail= admin.getEmail();
        SpannableString AdminemailSpan = new SpannableString(Adminemail + adminEmail);
        AdminemailSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, Adminemail.length(), 0);

        holder.AdminId.setText(AdminIdSpan);
        holder.Adminemail.setText(AdminemailSpan);

    }

    @Override
    public int getItemCount() {
        return adminList.size();
    }


    public class AdminViewHolder extends  RecyclerView.ViewHolder{
        TextView AdminId, Adminemail;

        public AdminViewHolder(@NonNull View itemView) {
            super(itemView);
            AdminId = itemView.findViewById(R.id.AdminId);
            Adminemail = itemView.findViewById(R.id.Adminemail);
        }
    }

    public void filterList(List<AdminModelClass> filteredList) {
        adminList = filteredList;
        notifyDataSetChanged();
    }

}
