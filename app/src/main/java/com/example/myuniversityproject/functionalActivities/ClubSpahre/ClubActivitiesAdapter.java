package com.example.myuniversityproject.functionalActivities.ClubSpahre;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.myuniversityproject.R;

import java.io.File;
import java.util.List;

public class ClubActivitiesAdapter extends RecyclerView.Adapter<ClubActivitiesAdapter.ViewHolder> {

    private Context context;
    private List<ClubActivityModelClass> clubList;
    private OnJoinClickListener joinClickListener;

    public ClubActivitiesAdapter(Context context, List<ClubActivityModelClass> clubList, OnJoinClickListener listener) {
        this.context = context;
        this.clubList = clubList;
        this.joinClickListener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_club, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ClubActivityModelClass club = clubList.get(position);

        holder.clubName.setText(club.getName());
        holder.clubDescription.setText(club.getDescription());

        // ✅ Load Image from Local Storage
        Glide.with(context).load(new File(club.getImageUrl())).into(holder.clubImage);

        // ✅ **Join Button Click Listener**
        holder.btnJoinClub.setOnClickListener(v -> {
            if (joinClickListener != null) {
                joinClickListener.onJoinClick(club.getId());
            }
        });
    }

    @Override
    public int getItemCount() {
        return clubList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView clubImage;
        TextView clubName, clubDescription;
        Button btnJoinClub;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            clubImage = itemView.findViewById(R.id.clubImage);
            clubName = itemView.findViewById(R.id.clubName);
            clubDescription = itemView.findViewById(R.id.clubDes);
            btnJoinClub = itemView.findViewById(R.id.btnJoinClub);
        }
    }

    public interface OnJoinClickListener {
        void onJoinClick(int clubId);
    }
}
