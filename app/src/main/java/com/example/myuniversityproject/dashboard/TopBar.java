package com.example.myuniversityproject.dashboard;
import static com.bumptech.glide.Glide.init;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.example.myuniversityproject.R;

public class TopBar extends LinearLayout {
    private TextView userNameTextView;
    private ImageView profileImageView;
    private TextView userRoleTextView; // Add this line

    public TopBar(Context context) {
        super(context);
        init(context, null);
    }

    public TopBar(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init(context, attrs);
    }

    public TopBar(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        inflate(context, R.layout.top_bar, this);
        userNameTextView = findViewById(R.id.userName);
        profileImageView = findViewById(R.id.profileImage);
        userRoleTextView = findViewById(R.id.userRole); // Initialize this
    }

    public void setUserName(String userName) {
        userNameTextView.setText(userName);
    }

    public void setUserPhoto(String userPhotoUrl) {
        if (userPhotoUrl != null) {
            Glide.with(getContext())
                    .load(userPhotoUrl)
                    .apply(RequestOptions.circleCropTransform())
                    .into(profileImageView);
        } else {
            profileImageView.setImageResource(R.drawable.ic_profile_placeholder);
        }
    }

    public void setUserRole(String userRole) { // Add this method
        userRoleTextView.setText(userRole);
}
}
