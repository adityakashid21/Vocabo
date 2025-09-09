package com.example.vocabo.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vocabo.R;
import com.example.vocabo.model.Flashcard;

import java.util.ArrayList;
import java.util.List;

public class FlashcardAdapter extends RecyclerView.Adapter<FlashcardAdapter.CardVH> {
    public interface Listener {
        void onSpeakClicked(Flashcard card);
    }

    private final List<Flashcard> data = new ArrayList<>();
    private final Listener listener;

    public FlashcardAdapter(Listener listener) {
        this.listener = listener;
    }

    public void submit(List<Flashcard> items) {
        data.clear();
        if (items != null) data.addAll(items);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CardVH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_flashcard, parent, false);
        return new CardVH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull CardVH holder, int position) {
        Flashcard c = data.get(position);
        holder.tvTerm.setText(c.getTerm());
        holder.tvMeaning.setText(c.getMeaning());
        holder.tvExampleDe.setText(c.getExampleDe());
        holder.tvExampleEn.setText(c.getExampleEn());
        holder.btnSpeak.setOnClickListener(v -> {
            if (listener != null) listener.onSpeakClicked(c);
        });
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class CardVH extends RecyclerView.ViewHolder {
        TextView tvTerm, tvMeaning, tvExampleDe, tvExampleEn;
        ImageButton btnSpeak;
        CardVH(@NonNull View itemView) {
            super(itemView);
            tvTerm = itemView.findViewById(R.id.tvTerm);
            tvMeaning = itemView.findViewById(R.id.tvMeaning);
            tvExampleDe = itemView.findViewById(R.id.tvExampleDe);
            tvExampleEn = itemView.findViewById(R.id.tvExampleEn);
            btnSpeak = itemView.findViewById(R.id.btnSpeak);
        }
    }
}
