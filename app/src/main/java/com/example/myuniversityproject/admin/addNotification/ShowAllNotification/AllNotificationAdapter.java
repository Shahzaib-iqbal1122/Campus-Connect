package com.example.myuniversityproject.admin.addNotification.ShowAllNotification;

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
import com.example.myuniversityproject.admin.EmergencyContects.EmergencyContactModel;


import java.util.List;

public class AllNotificationAdapter extends RecyclerView.Adapter<AllNotificationAdapter.ViewHolder> {

    private List<ShowAllNotificationModelClass> notificationList;
    private Context context;

    public AllNotificationAdapter(Context context, List<ShowAllNotificationModelClass> notificationList) {
        this.context = context;
        this.notificationList = notificationList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        TextView NotifyIdTextView, NotifyNameTextView, NotifyDesTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            NotifyIdTextView = itemView.findViewById(R.id.NotifyIdTextView);
            NotifyNameTextView = itemView.findViewById(R.id.NotifyNameTextView);
            NotifyDesTextView = itemView.findViewById(R.id.NotifyDesTextView);
        }
    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.showallnotificationadmin, parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        ShowAllNotificationModelClass notifi = notificationList.get(position);

        String boldNotifyId = "Notification-Id: ";
        int NotifyId = notifi.getNotifyId();
        SpannableString NotifyIdSpan = new SpannableString(boldNotifyId + NotifyId);
        NotifyIdSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, boldNotifyId.length(), 0);

        // Club Description bold part
        String BoldNotifyName = "Notification Name: ";
        String NotifyName = notifi.getNotifyName();
        SpannableString NotifyNameSpan = new SpannableString(BoldNotifyName + NotifyName);
        NotifyNameSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, BoldNotifyName.length(), 0);

        String BoldNotifyDes = "Notification Des: ";
        String NotifyDes = notifi.getNotifyDes();
        SpannableString NotifyDesSpan = new SpannableString(BoldNotifyDes + NotifyDes);
        NotifyDesSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, BoldNotifyDes.length(), 0);

        // Apply the styled text
        holder.NotifyIdTextView.setText(NotifyIdSpan);
        holder.NotifyNameTextView.setText(NotifyNameSpan);
        holder.NotifyDesTextView.setText(NotifyDesSpan);
    }

    @Override
    public int getItemCount() {
        return notificationList.size();
    }

    public void filterList(List<ShowAllNotificationModelClass> filteredList) {
        notificationList = filteredList;
        notifyDataSetChanged();
    }
}
