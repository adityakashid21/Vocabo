package com.example.vocabo.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.vocabo.R;

import java.util.ArrayList;
import java.util.List;

public class LeaderboardAdapter extends RecyclerView.Adapter<LeaderboardAdapter.VH> {

    public static class Item {
        public final String name;
        public final int xp;
        public final int streak;
        public Item(String name, int xp, int streak) { this.name = name; this.xp = xp; this.streak = streak; }
    }

    private final List<Item> data = new ArrayList<>();

    public void submit(List<Item> items) {
        data.clear();
        if (items != null) data.addAll(items);
        notifyDataSetChanged();
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_leaderboard, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Item it = data.get(position);
        h.tvName.setText(it.name);
        h.tvSubtitle.setText("Streak: " + it.streak + " days");
        h.tvXP.setText(it.xp + " XP");
        // Placeholder avatar
        h.img.setImageResource(R.mipmap.ic_launcher_round);
    }

    @Override public int getItemCount() { return data.size(); }

    static class VH extends RecyclerView.ViewHolder {
        ImageView img; TextView tvName; TextView tvSubtitle; TextView tvXP;
        VH(@NonNull View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgAvatar);
            tvName = itemView.findViewById(R.id.tvName);
            tvSubtitle = itemView.findViewById(R.id.tvSubtitle);
            tvXP = itemView.findViewById(R.id.tvXP);
        }
    }
}
