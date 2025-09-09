package com.example.vocabo.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vocabo.R;

import java.util.ArrayList;
import java.util.List;

public class QuizOptionAdapter extends RecyclerView.Adapter<QuizOptionAdapter.VH> {
    public interface Listener { void onOptionSelected(String value); }

    private final List<String> data = new ArrayList<>();
    private final Listener listener;

    public QuizOptionAdapter(Listener listener) { this.listener = listener; }

    public void submit(List<String> options) {
        data.clear();
        if (options != null) data.addAll(options);
        notifyDataSetChanged();
    }

    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_quiz_option, parent, false);
        return new VH(v);
    }

    @Override public void onBindViewHolder(@NonNull VH h, int position) {
        String value = data.get(position);
        h.tv.setText(value);
        h.itemView.setOnClickListener(v -> { if (listener != null) listener.onOptionSelected(value); });
    }

    @Override public int getItemCount() { return data.size(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView tv;
        VH(@NonNull View itemView) { super(itemView); tv = itemView.findViewById(R.id.tvOption); }
    }
}
