package com.example.myuniversityproject.bottomBarButtom.Discussion;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;

import java.util.List;

public class DiscussionAdapter extends RecyclerView.Adapter<DiscussionAdapter.DiscussionViewHolder> {

    private int userId ;

    private List<DiscussionModel> discussionList;

    public DiscussionAdapter(List<DiscussionModel> discussionList) {
        this.discussionList = discussionList;
    }

    @NonNull
    @Override
    public DiscussionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_discussion, parent, false);
        return new DiscussionViewHolder(view);
    }



    @Override
    public void onBindViewHolder(@NonNull DiscussionViewHolder holder, int position) {
        DiscussionModel discussion = discussionList.get(position);
        Log.d("DEBUG", "Binding Discussion - ID: " + discussion.getId() + ", UserID: " + discussion.getUserId());

        holder.txtUserId.setText("Student-ID: " + discussion.getUserId());  // Show user_id
        holder.txtDiscussion.setText(discussion.getDiscussionText());
        holder.txtTimestamp.setText(discussion.getTimestamp());
    }

    @Override
    public int getItemCount() {
        return discussionList.size();
    }

    public static class DiscussionViewHolder extends RecyclerView.ViewHolder {
        TextView txtUserId, txtDiscussion, txtTimestamp;

        public DiscussionViewHolder(@NonNull View itemView) {
            super(itemView);
            txtUserId = itemView.findViewById(R.id.txtUserId);  // Changed from txtUserName
            txtDiscussion = itemView.findViewById(R.id.txtDiscussion);
            txtTimestamp = itemView.findViewById(R.id.txtTimestamp);
        }
    }
}
