package com.example.fortifiedvault;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class SecretAdapter extends RecyclerView.Adapter<SecretAdapter.ViewHolder> {

    private List<String> secretList;

    public SecretAdapter(List<String> secretList) {
        this.secretList = secretList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_secret, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String title = secretList.get(position);
        holder.tvTitle.setText(title);

        // 🟢 NEW: Handle the Click!
        holder.itemView.setOnClickListener(view -> {
            // 1. Get the Context so we can start an activity
            android.content.Context context = view.getContext();

            // 2. Prepare the Intent to go to EditorActivity
            android.content.Intent intent = new android.content.Intent(context, EditorActivity.class);

            // 3. Pass the filename (Title) so the Editor knows what to open
            intent.putExtra("EXTRA_TITLE", title);

            // 4. Go!
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return secretList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle;

        public ViewHolder(View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
        }
    }
}