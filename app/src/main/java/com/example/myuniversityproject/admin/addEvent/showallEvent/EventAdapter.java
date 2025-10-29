package com.example.myuniversityproject.admin.addEvent.showallEvent;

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

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    private List<AdminEventModel> eventList;
    private Context context;

    public EventAdapter(List<AdminEventModel> eventList, Context context) {
        this.eventList = eventList;
        this.context = context;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder( ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.alleventforadmin, parent, false);
        return new EventViewHolder(view);
    }

    @Override
    public void onBindViewHolder( EventViewHolder holder, int position) {
        AdminEventModel event = eventList.get(position);

        String EventId = "Event-Id: ";
        int event_id = event.getEventId();
        SpannableString EventIdSpan = new SpannableString(EventId + event_id);
        EventIdSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, EventId.length(), 0);

        String Eventname = "Event-Name: ";
        String eventname= event.getEventName();
        SpannableString EventnameSpan = new SpannableString(Eventname + eventname);
        EventnameSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, Eventname.length(), 0);

        String Eventdes = "Event-Des: ";
        String eventdes = event.getEventDescription();
        SpannableString EventdesSpan = new SpannableString(Eventdes + eventdes);
        EventdesSpan.setSpan(new StyleSpan(Typeface.BOLD), 0, Eventdes.length(), 0);

        holder.eventId.setText(EventIdSpan);
        holder.eventName.setText(EventnameSpan);
        holder.eventDescription.setText(EventdesSpan);

    }

    @Override
    public int getItemCount() {
        return eventList.size();
    }

    public class EventViewHolder extends RecyclerView.ViewHolder {
        TextView eventId, eventName, eventDescription;

        public EventViewHolder(@NonNull View itemView) {
            super(itemView);
            eventId = itemView.findViewById(R.id.eventIdText);
            eventName = itemView.findViewById(R.id.eventNameText);
            eventDescription = itemView.findViewById(R.id.eventDescriptionText);
        }
    }


    public void filterList(List<AdminEventModel> filteredList) {
        eventList = filteredList;
        notifyDataSetChanged();
    }
}