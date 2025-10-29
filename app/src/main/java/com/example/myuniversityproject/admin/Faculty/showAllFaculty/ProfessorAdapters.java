package com.example.myuniversityproject.admin.Faculty.showAllFaculty;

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
import com.example.myuniversityproject.admin.Grade.showAllGrade.GradeAdapters;
import com.example.myuniversityproject.admin.Grade.showAllGrade.GradeModelClass;

import java.util.List;

public class ProfessorAdapters extends RecyclerView.Adapter<ProfessorAdapters.ViewHolder> {

    private List<FacultyModelClass> FacultyList;
    private Context context;

    public ProfessorAdapters(Context context, List<FacultyModelClass> FacultyList) {
        this.context = context;
        this.FacultyList = FacultyList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        TextView tvuserId, tvProfessor;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvuserId = itemView.findViewById(R.id.tvuserId);
            tvProfessor = itemView.findViewById(R.id.tvProfessor);
        }
    }


    @NonNull
    @Override
    public ProfessorAdapters.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_show_all_professor, parent,false);
        return new ProfessorAdapters.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ProfessorAdapters.ViewHolder holder, int position) {
        FacultyModelClass Faculty = FacultyList.get(position);

        String UserId = "UserId: ";
        int id = Faculty.getUserId();
        SpannableString UserIdSpan = new SpannableString(UserId + id);
        UserIdSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, UserId.length(), 0);

        // Club Description bold part
        String Professor = "Professor: ";
        String professor = Faculty.getProfessor();
        SpannableString ProfessroNameSpan = new SpannableString(Professor + professor);
        ProfessroNameSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, Professor.length(), 0);


        // Apply the styled text
        holder.tvuserId.setText(UserIdSpan);
        holder.tvProfessor.setText(ProfessroNameSpan);

    }

    @Override
    public int getItemCount() {
        return FacultyList.size();
    }

    public void filterList(List<FacultyModelClass> filteredList) {
        FacultyList = filteredList;
        notifyDataSetChanged();
    }
}

