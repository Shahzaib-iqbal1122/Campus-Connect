package com.example.myuniversityproject.admin.Grade.showAllGrade;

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
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.AllNotificationAdapter;
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.ShowAllNotificationModelClass;

import java.util.List;

public class GradeAdapters extends RecyclerView.Adapter<GradeAdapters.ViewHolder> {

    private List<GradeModelClass> GradeList;
    private Context context;

    public GradeAdapters(Context context, List<GradeModelClass> GradeList) {
        this.context = context;
        this.GradeList = GradeList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        TextView userId, CourseCode, Grades;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            userId = itemView.findViewById(R.id.userId);
            CourseCode = itemView.findViewById(R.id.CourseCode);
            Grades = itemView.findViewById(R.id.Grades);
        }
    }


    @NonNull
    @Override
    public GradeAdapters.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_show_all_grades, parent,false);
        return new GradeAdapters.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(GradeAdapters.ViewHolder holder, int position) {
        GradeModelClass grade = GradeList.get(position);

        String UserId = "UserId: ";
        int id = grade.getUserId();
        SpannableString UserIdSpan = new SpannableString(UserId + id);
        UserIdSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, UserId.length(), 0);

        // Club Description bold part
        String courseCode = "Course Code: ";
        String course = grade.getCourseCode();
        SpannableString CourseCodeSpan = new SpannableString(courseCode + course);
        CourseCodeSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, courseCode.length(), 0);

        String Grades = " Grades: ";
        String grades = grade.getGrades();
        SpannableString gradesSpan = new SpannableString(Grades + grades);
        gradesSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, Grades.length(), 0);

        // Apply the styled text
        holder.userId.setText(UserIdSpan);
        holder.CourseCode.setText(CourseCodeSpan);
        holder.Grades.setText(gradesSpan);
    }

    @Override
    public int getItemCount() {
        return GradeList.size();
    }

    public void filterList(List<GradeModelClass> filteredList) {
        GradeList = filteredList;
        notifyDataSetChanged();
    }
}