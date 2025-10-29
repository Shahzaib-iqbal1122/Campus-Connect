package com.example.myuniversityproject.admin.SamesterAndDegree.AllDandSforAdmin;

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
import com.example.myuniversityproject.admin.Location.LocationAdapter;
import com.example.myuniversityproject.admin.Location.LocationModelClass;

import java.util.List;

public class DandSAdapter extends  RecyclerView.Adapter<DandSAdapter.ViewHolder> {

    private List<DandSModelClass> DandSList;
    private Context context;

    public DandSAdapter(Context context, List<DandSModelClass> dandSList) {
        this.context = context;
        DandSList = dandSList;
    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_degreeandsamester_admin, parent,false);
        return new DandSAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        DandSModelClass DandS = DandSList.get(position);

        String userId = "Id: ";
        int Id = DandS.getId();
        SpannableString UserIdSpan = new SpannableString(userId + Id);
        UserIdSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, userId.length(), 0);

        // Club Description bold part
        String username = "Name: ";
        String name = DandS.getUsername();
        SpannableString usernameSpan = new SpannableString(username + name);
        usernameSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, username.length(), 0);

        String Degree = "Degree: ";
        String degree = DandS.getDegree();
        SpannableString degreeSpan = new SpannableString(Degree + degree);
        degreeSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, Degree.length(), 0);

        String Samester = "Semester: ";
        String samester = DandS.getSemester();
        SpannableString samesterSpan = new SpannableString(Samester + samester);
        samesterSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, Samester.length(), 0);

        holder.UserId.setText(UserIdSpan);
        holder.Userusername.setText(usernameSpan);
        holder.userDegree.setText(degreeSpan);
        holder.userSamester.setText(samesterSpan);

    }

    @Override
    public int getItemCount() {
        return DandSList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{
        TextView UserId, Userusername, userDegree, userSamester;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            UserId = itemView.findViewById(R.id.UserId);
            Userusername = itemView.findViewById(R.id.Userusername);
            userDegree = itemView.findViewById(R.id.userDegree);
            userSamester= itemView.findViewById(R.id.userSamester);
        }
    }

    public void filterList(List<DandSModelClass> filteredList) {
        DandSList = filteredList;
        notifyDataSetChanged();
    }
}
