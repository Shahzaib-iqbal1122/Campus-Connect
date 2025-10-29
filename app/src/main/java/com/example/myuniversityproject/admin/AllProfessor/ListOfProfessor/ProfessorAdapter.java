package com.example.myuniversityproject.admin.AllProfessor.ListOfProfessor;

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

public class ProfessorAdapter extends RecyclerView.Adapter<ProfessorAdapter.ViewHolder> {

private List<ProfessorModelClass> PorfessorList;
private Context context;

public ProfessorAdapter(Context context, List<ProfessorModelClass> PorfessorList) {
    this.context = context;
    this.PorfessorList = PorfessorList;
}

public static class ViewHolder extends RecyclerView.ViewHolder{

    TextView tv_Id, tv_professorname, tv_department,  tv_semesterNo;

    public ViewHolder(@NonNull View itemView) {
        super(itemView);
        tv_Id = itemView.findViewById(R.id.tv_Id);
        tv_professorname = itemView.findViewById(R.id.tv_professorname);
        tv_department = itemView.findViewById(R.id.tv_department);
        tv_semesterNo = itemView.findViewById(R.id.tv_semesterNo); // new line
    }
}


@NonNull
@Override
public ProfessorAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    View view = LayoutInflater.from(context).inflate(R.layout.item_list_of_professor, parent,false);
    return new ProfessorAdapter.ViewHolder(view);
}

@Override
public void onBindViewHolder(ProfessorAdapter.ViewHolder holder, int position) {
    ProfessorModelClass professor = PorfessorList.get(position);

    String Id = "Id: ";
    int id = professor.getId();
    SpannableString IdSpan = new SpannableString(Id + id);
    IdSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, Id.length(), 0);

    // Club Description bold part
    String professorName = "Professor Name: ";
    String getprofessorname = professor.getProfessorName();
    SpannableString professorSpan = new SpannableString(professorName + getprofessorname);
    professorSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, professorName.length(), 0);

    String ProfessorDepartment = " Department: ";
    String department = professor.getDepartment();
    SpannableString separtmentSpan = new SpannableString(ProfessorDepartment + department);
    separtmentSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, ProfessorDepartment.length(), 0);

    String semesterText = " Semester No: ";
    int semesterNo = professor.getSemesterNo();
    SpannableString semesterSpan = new SpannableString(semesterText + semesterNo);
    semesterSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, semesterText.length(), 0);

    // Apply the styled text
    holder.tv_Id.setText(IdSpan);
    holder.tv_professorname.setText(professorSpan);
    holder.tv_department.setText(separtmentSpan);
    holder.tv_semesterNo.setText(semesterSpan);
}

@Override
public int getItemCount() {
    return PorfessorList.size();
}

public void filterList(List<ProfessorModelClass> filteredList) {
    PorfessorList = filteredList;
    notifyDataSetChanged();
}
}