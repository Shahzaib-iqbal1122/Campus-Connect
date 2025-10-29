package com.example.myuniversityproject.admin.AddClub.UserJoinedClub;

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

public class UserJoinAdapter extends RecyclerView.Adapter<UserJoinAdapter.ViewHolder> {
    private List<StudentJoinedClubModelClass> clublist;
    private Context context;

    public UserJoinAdapter(List<StudentJoinedClubModelClass> clublist, Context context) {
        this.clublist = clublist;
        this.context = context;
    }

    public static class ViewHolder extends  RecyclerView.ViewHolder{

        TextView clubIdTextView, userIdTextView, userNameTextView;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            clubIdTextView = itemView.findViewById(R.id.clubIdTextView);
            userIdTextView = itemView.findViewById(R.id.userIdTextView);
            userNameTextView = itemView.findViewById(R.id.userNameTextView);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.adminuserjoinclub, parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        StudentJoinedClubModelClass club = clublist.get(position);


        String boldUserId = "User-Id: ";
        int userId = club.getUserId();
        SpannableString userIdSpan = new SpannableString(boldUserId + userId);
        userIdSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, boldUserId.length(), 0);

        // Club Description bold part
        String boldusername = "Username: ";
        String username = club.getUsername();
        SpannableString usernameSpan = new SpannableString(boldusername + username);
        usernameSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, boldusername.length(), 0);

        holder.clubIdTextView.setText("Club-Id: " + club.getClubId());

        // Apply the styled text
        holder.userIdTextView.setText(userIdSpan);
        holder.userNameTextView.setText(usernameSpan);

    }

    @Override
    public int getItemCount() {
        return clublist.size();
    }

    public void filterList(List<StudentJoinedClubModelClass> filteredList) {
        clublist = filteredList;
        notifyDataSetChanged();
    }
}
