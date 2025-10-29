package com.example.myuniversityproject.admin.Discussion;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myuniversityproject.R;
import com.example.myuniversityproject.database.DatabaseHelper;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AdminDiscussionAdapter extends RecyclerView.Adapter<AdminDiscussionAdapter.ViewHolder> {
    private Context context;
    private List<DiscussionModel> discussionList;
    private DatabaseHelper dbHelper;
    ;

    public AdminDiscussionAdapter(Context context, List<DiscussionModel> discussionList, DatabaseHelper dbHelper) {
        this.context = context;
        this.discussionList = discussionList;
        this.dbHelper = dbHelper;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_show_discussion_admin, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DiscussionModel model = discussionList.get(position);
        holder.studentId.setText("Student-ID: " + model.getUserId());
        holder.discussionText.setText(model.getDiscussionText());


        // Convert timestamp to readable local time
        String timestamp = model.getTimestamp();
        long timestampLong = Long.parseLong(timestamp);  // Assuming the timestamp is a long in milliseconds
        Date date = new Date(timestampLong);

        // Format the date to 12-hour format with AM/PM
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd hh:mm a", Locale.getDefault());  // 12-hour format with AM/PM
        String formattedDate = sdf.format(date);

        holder.timestamp.setText(formattedDate);




        holder.deleteBtn.setOnClickListener(v -> {
            boolean deleted = dbHelper.deleteDiscussionById(discussionList.get(position).getDiscussionId());

            if (deleted) {
                discussionList.remove(position);
                notifyItemRemoved(position);
                Toast.makeText(context, "Discussion deleted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(context, "Failed to delete", Toast.LENGTH_SHORT).show();
            }
        });


    }

    @Override
    public int getItemCount() {
        return discussionList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView studentId, discussionText, timestamp;
        ImageView deleteBtn;

        public ViewHolder(View itemView) {
            super(itemView);
            studentId = itemView.findViewById(R.id.admin_student_id);
            discussionText = itemView.findViewById(R.id.admin_discussion_text);
            timestamp = itemView.findViewById(R.id.admin_timestamp);
            deleteBtn = itemView.findViewById(R.id.delete_discussion);
        }
    }

}
