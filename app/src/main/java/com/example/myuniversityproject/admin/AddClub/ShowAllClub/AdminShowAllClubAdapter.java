package com.example.myuniversityproject.admin.AddClub.ShowAllClub;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.ShowAllNotificationModelClass;
import com.example.myuniversityproject.functionalActivities.ClubSpahre.ClubActivityModelClass;

import java.util.List;

public class AdminShowAllClubAdapter extends RecyclerView.Adapter<AdminShowAllClubAdapter.ViewHolder> {

    private List<ShowAllClubModelClass> clubList;
    private Context context;

    // ✅ Correct constructor
    public AdminShowAllClubAdapter(Context context, List<ShowAllClubModelClass> clubList) {
        this.context = context;
        this.clubList = clubList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView clubIdTextView, clubNameTextView, clubDescTextView;

        public ViewHolder(View itemView) {
            super(itemView);
            clubIdTextView = itemView.findViewById(R.id.clubIdTextView);
            clubNameTextView = itemView.findViewById(R.id.clubNameTextView);
            clubDescTextView = itemView.findViewById(R.id.clubDescTextView);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_adminshowallclub, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        ShowAllClubModelClass club = clubList.get(position);
        holder.clubIdTextView.setText("Club ID: " + club.getClubId());
//        holder.clubNameTextView.setText("Club Name: \n" + club.getClubName());
//        holder.clubDescTextView.setText("Club Description: \n" + club.getClubDescription());

        // Club Name bold part
        String boldNameLabel = "Club Name: ";
        String clubName = club.getClubName();
        SpannableString nameSpan = new SpannableString(boldNameLabel + clubName);
        nameSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, boldNameLabel.length(), 0);

        // Club Description bold part
        String boldDescLabel = "Club Description: ";
        String clubDesc = club.getClubDescription();
        SpannableString descSpan = new SpannableString(boldDescLabel + clubDesc);
        descSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, boldDescLabel.length(), 0);

        // Apply the styled text
        holder.clubNameTextView.setText(nameSpan);
        holder.clubDescTextView.setText(descSpan);

    }

    @Override
    public int getItemCount() {
        return clubList.size();
    }

    public void filterList(List<ShowAllClubModelClass> filteredList) {
        clubList = filteredList;
        notifyDataSetChanged();
    }
}
