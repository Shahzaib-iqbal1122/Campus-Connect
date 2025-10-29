package com.example.myuniversityproject.admin.AcdemicSchdule.showallAcademic;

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
import com.example.myuniversityproject.admin.SamesterAndDegree.AllDandSforAdmin.DandSModelClass;

import java.util.List;

public class AcademicAdapter extends  RecyclerView.Adapter<AcademicAdapter.ViewHolder> {

private List<AcademicModelClass> AcademicList;
private Context context;

    public AcademicAdapter(Context context, List<AcademicModelClass> academicList) {
        this.context = context;
        AcademicList = academicList;
    }


    @NonNull
@Override
public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
    View view = LayoutInflater.from(context).inflate(R.layout.item_academic_for_admin, parent,false);
    return new AcademicAdapter.ViewHolder(view);
}

@Override
public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
    AcademicModelClass Academic = AcademicList.get(position);

    String userId = "UserId: ";
    int Id = Academic.getUserId();
    SpannableString UserIdSpan = new SpannableString(userId + Id);
    UserIdSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, userId.length(), 0);

    // Club Description bold part
    String CourseCode = "Course Code: ";
    String course = Academic.getCourseCodes();
    SpannableString CourseCodeSpan = new SpannableString(CourseCode + course);
    CourseCodeSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, CourseCode.length(), 0);

    String Day = "Days: ";
    String day = Academic.getDays();
    SpannableString DaySpan = new SpannableString(Day + day);
    DaySpan.setSpan(new StyleSpan(Typeface.BOLD), 0, Day.length(), 0);

    String Time = "Times: ";
    String time = Academic.getTimes();
    SpannableString samesterSpan = new SpannableString(Time + time);
    samesterSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, Time.length(), 0);

    holder.tvuserId.setText(UserIdSpan);
    holder.tvCourseCode.setText(CourseCodeSpan);
    holder.tvDay.setText(DaySpan);
    holder.tvTime.setText(samesterSpan);

}

@Override
public int getItemCount() {
    return AcademicList.size();
}

public class ViewHolder extends RecyclerView.ViewHolder{
    TextView tvuserId, tvCourseCode, tvDay, tvTime;

    public ViewHolder(@NonNull View itemView) {
        super(itemView);
        tvuserId = itemView.findViewById(R.id.tvuserId);
        tvCourseCode = itemView.findViewById(R.id.tvCourseCode);
        tvDay = itemView.findViewById(R.id.tvDay);
        tvTime= itemView.findViewById(R.id.tvTime);
    }
}

public void filterList(List<AcademicModelClass> filteredList) {
    AcademicList = filteredList;
    notifyDataSetChanged();
}
}

