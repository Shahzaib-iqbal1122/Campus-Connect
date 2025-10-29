package com.example.myuniversityproject.admin.Location;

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
import com.example.myuniversityproject.admin.AcdemicSchdule.showallAcademic.AcademicModelClass;
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.AllNotificationAdapter;
import com.example.myuniversityproject.admin.addNotification.ShowAllNotification.ShowAllNotificationModelClass;

import java.util.List;

public class LocationAdapter extends RecyclerView.Adapter<LocationAdapter.ViewHolder>{

    private List<LocationModelClass> locationList;
    private Context context;

    public LocationAdapter(Context context, List<LocationModelClass> locationList) {
        this.context = context;
        this.locationList = locationList;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        TextView locationId, locationname, locationlatitude, locationlongitude;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            locationId = itemView.findViewById(R.id.locationId);
            locationname = itemView.findViewById(R.id.locationname);
            locationlatitude = itemView.findViewById(R.id.locationlatitude);
            locationlongitude= itemView.findViewById(R.id.locationlongitude);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_show_all_location_admin, parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull LocationAdapter.ViewHolder holder, int position) {
        LocationModelClass location = locationList.get(position);

        String LocationId = "Id: ";
        int Id = location.getId();
        SpannableString locationIdSpan = new SpannableString(LocationId + Id);
        locationIdSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, LocationId.length(), 0);

        // Club Description bold part
        String LocationName = "Name: ";
        String name = location.getName();
        SpannableString locationNameSpan = new SpannableString(LocationName + name);
        locationNameSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, LocationName.length(), 0);

        String locationLatitude = "Latitude: ";
        Double latitude = location.getLatitude();
        SpannableString LocationLatitudeSpan = new SpannableString(locationLatitude + latitude);
        LocationLatitudeSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, locationLatitude.length(), 0);

        String locationLongitude = "Longitude: ";
        Double longitude = location.getLongitude();
        SpannableString LocationLongitudeSpan = new SpannableString(locationLatitude + latitude);
        LocationLongitudeSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, locationLatitude.length(), 0);

        // Apply the styled text
        holder.locationId.setText(locationIdSpan);
        holder.locationname.setText(locationNameSpan);
        holder.locationlatitude.setText(LocationLatitudeSpan);
        holder.locationlongitude.setText(LocationLongitudeSpan);
    }

    @Override
    public int getItemCount() {
        return locationList.size();
    }

    public void filterList(List<LocationModelClass> filteredList) {
        locationList = filteredList;
        notifyDataSetChanged();
    }
}
