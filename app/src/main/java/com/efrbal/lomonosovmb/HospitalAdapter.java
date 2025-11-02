package com.efrbal.lomonosovmb;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class HospitalAdapter extends RecyclerView.Adapter<HospitalAdapter.HospitalViewHolder> {

    private List<Hospital> hospitalList;
    private OnHospitalClickListener listener;

    public interface OnHospitalClickListener {
        void onHospitalClick(Hospital hospital);
    }

    public HospitalAdapter(List<Hospital> hospitalList) {
        this.hospitalList = new ArrayList<>(hospitalList);
    }

    public void setOnHospitalClickListener(OnHospitalClickListener listener) {
        this.listener = listener;
    }

    public void updateList(List<Hospital> newList) {
        hospitalList.clear();
        hospitalList.addAll(newList);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public HospitalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_hospital, parent, false);
        return new HospitalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HospitalViewHolder holder, int position) {
        Hospital hospital = hospitalList.get(position);

        holder.name.setText(hospital.getName());
        holder.address.setText(hospital.getAddress());

        // Если телефон пустой, показываем "Телефон не указан"
        if (hospital.getPhone().isEmpty()) {
            holder.phone.setText("Телефон не указан");
            holder.phone.setTextColor(0xFF999999); // серый цвет
        } else {
            holder.phone.setText(hospital.getPhone());
            holder.phone.setTextColor(0xFF2196F3); // синий цвет
        }

        // Обработчик клика на элемент
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (listener != null) {
                    listener.onHospitalClick(hospital);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return hospitalList.size();
    }

    static class HospitalViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        TextView address;
        TextView phone;

        public HospitalViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.tv_hospital_name);
            address = itemView.findViewById(R.id.tv_hospital_address);
            phone = itemView.findViewById(R.id.tv_hospital_phone);
        }
    }
}