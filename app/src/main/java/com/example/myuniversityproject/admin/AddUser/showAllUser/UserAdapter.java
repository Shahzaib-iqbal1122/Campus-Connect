package com.example.myuniversityproject.admin.AddUser.showAllUser;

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

public class UserAdapter extends RecyclerView.Adapter<UserAdapter.ViewHolder>{

    private List<UserModel> userList;
    private Context context;

    public UserAdapter(Context context, List<UserModel> userList) {
        this.context = context;
        this.userList = userList;
    }


    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_list_user_admin, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull UserAdapter.ViewHolder holder, int position) {
        UserModel user = userList.get(position);

        String UserId = "User-Id: ";
        int user_id = user.getId();
        SpannableString UserIdSpan = new SpannableString(UserId + user_id);
        UserIdSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, UserId.length(), 0);

        String Username = "Username: ";
        String username= user.getUsername();
        SpannableString UsernameSpan = new SpannableString(Username + username);
        UsernameSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, Username.length(), 0);

        String Useremail = "Email: ";
        String email = user.getEmail();
        SpannableString emailSpan = new SpannableString(Useremail + email);
        emailSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, Useremail.length(), 0);

        holder.UserId.setText(UserIdSpan);
        holder.Userusername.setText(UsernameSpan);
        holder.Useremail.setText(emailSpan);
    }

    @Override
    public int getItemCount() {
        return userList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView UserId,Userusername,Useremail;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            UserId = itemView.findViewById(R.id.UserId);
            Userusername = itemView.findViewById(R.id.Userusername);
            Useremail = itemView.findViewById(R.id.Useremail);

        }
    }

    public void filterList(List<UserModel> filteredList) {
        userList = filteredList;
        notifyDataSetChanged();
    }
}
