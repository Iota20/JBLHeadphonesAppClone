package com.it.jblheadphonesappclone;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.imageview.ShapeableImageView;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private List<Headphone> headphoneList;
    private OnProductClickListener listener;

    public interface OnProductClickListener {
        void onProductClick(Headphone headphone);
    }

    public ProductAdapter(List<Headphone> headphoneList, OnProductClickListener listener) {
        this.headphoneList = headphoneList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Headphone headphone = headphoneList.get(position);
        holder.productName.setText(headphone.getName());
        holder.productImage.setImageResource(headphone.getImageResId());
        holder.itemView.setOnClickListener(v -> listener.onProductClick(headphone));
    }

    @Override
    public int getItemCount() {
        return headphoneList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView productName;
        ShapeableImageView productImage;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            productName = itemView.findViewById(R.id.productName);
            productImage = itemView.findViewById(R.id.productImage);
        }
    }
}