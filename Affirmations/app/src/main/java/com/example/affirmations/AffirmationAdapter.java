package com.example.affirmations;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// ادابتر لقائمة العبارات
public class AffirmationAdapter extends RecyclerView.Adapter<AffirmationAdapter.AffirmationViewHolder> {

    private final Context mContext;
    private final List<Affirmation> mDataset;

    public AffirmationAdapter(Context context, List<Affirmation> dataset) {
        this.mContext = context;
        this.mDataset = dataset;
    }

    @NonNull
    @Override
    public AffirmationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_affirmation, parent, false);
        return new AffirmationViewHolder(view);
    }

    // بنحط الصورة والنص بالكرت
    @Override
    public void onBindViewHolder(@NonNull AffirmationViewHolder holder, int position) {
        Affirmation item = mDataset.get(position);
        String text = mContext.getString(item.getStringResId());
        holder.mTextAffirmation.setText(text);
        holder.mImageAffirmation.setImageResource(item.getImageResId());
        holder.mImageAffirmation.setContentDescription(text);
    }

    @Override
    public int getItemCount() {
        return mDataset.size();
    }

    public static class AffirmationViewHolder extends RecyclerView.ViewHolder {
        final ImageView mImageAffirmation;
        final TextView mTextAffirmation;

        public AffirmationViewHolder(@NonNull View itemView) {
            super(itemView);
            mImageAffirmation = itemView.findViewById(R.id.image_affirmation);
            mTextAffirmation = itemView.findViewById(R.id.text_affirmation);
        }
    }
}
