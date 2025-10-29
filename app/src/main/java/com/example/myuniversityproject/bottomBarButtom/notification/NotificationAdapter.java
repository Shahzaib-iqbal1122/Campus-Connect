package com.example.myuniversityproject.bottomBarButtom.notification;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;

import java.util.List;

public class NotificationAdapter extends RecyclerView.Adapter<NotificationAdapter.NotificationViewHolder> {

    private Context context;
    List<NotificationModelClass> notificationList;

    public NotificationAdapter(Context context, List<NotificationModelClass> notificationList) {
        this.context = context;
        this.notificationList = notificationList;
    }


    @NonNull
    @Override
    public NotificationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_notfication,parent,false);
        return new NotificationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NotificationAdapter.NotificationViewHolder holder, int position) {
        NotificationModelClass notification = notificationList.get(position);
        holder.Notification_name.setText(notification.getName());
        holder.Notification_Des.setText(notification.getDescription());

    }

    @Override
    public int getItemCount() {
        return notificationList.size();
    }


    public class NotificationViewHolder extends RecyclerView.ViewHolder {
        TextView Notification_name;
        TextView Notification_Des;

        public NotificationViewHolder(@NonNull View itemView) {
            super(itemView);
            Notification_name = itemView.findViewById(R.id.Notification_name);
            Notification_Des = itemView.findViewById(R.id.Notification_Des);
        }
    }


}
