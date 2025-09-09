package com.example.vocabo.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vocabo.R;
import com.example.vocabo.model.Lesson;

import java.util.ArrayList;
import java.util.List;

public class LessonListAdapter extends RecyclerView.Adapter<LessonListAdapter.LessonVH> {
    public interface Listener { void onLessonClicked(Lesson lesson); }

    private final List<Lesson> data = new ArrayList<>();
    private final Listener listener;

    public LessonListAdapter(Listener listener) { this.listener = listener; }

    public void submit(List<Lesson> items) {
        data.clear();
        if (items != null) data.addAll(items);
        notifyDataSetChanged();
    }

    @NonNull @Override
    public LessonVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_lesson, parent, false);
        return new LessonVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull LessonVH holder, int position) {
        Lesson l = data.get(position);
        holder.title.setText(l.getTitle());
        holder.meta.setText(l.getLevel() + " • " + l.getXpReward() + " XP");
        holder.itemView.setOnClickListener(v -> { if (listener != null) listener.onLessonClicked(l); });
    }

    @Override public int getItemCount() { return data.size(); }

    static class LessonVH extends RecyclerView.ViewHolder {
        TextView title, meta;
        LessonVH(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tvLessonTitle);
            meta = itemView.findViewById(R.id.tvLessonMeta);
        }
    }
}
