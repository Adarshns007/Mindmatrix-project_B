package com.prathamchikitse.app;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class HospitalFinderActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hospital_finder);

        findViewById(R.id.btn_back_hospital).setOnClickListener(v -> finish());

        // Emergency call buttons
        findViewById(R.id.btn_call_108).setOnClickListener(v -> dialNumber("108"));
        findViewById(R.id.btn_call_102).setOnClickListener(v -> dialNumber("102"));
        findViewById(R.id.btn_call_112).setOnClickListener(v -> dialNumber("112"));

        RecyclerView rv = findViewById(R.id.rv_hospitals);
        rv.setLayoutManager(new LinearLayoutManager(this));

        List<Hospital> hospitals = getSimulatedHospitals();
        rv.setAdapter(new HospitalAdapter(hospitals));
    }

    private void dialNumber(String number) {
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + number));
        startActivity(intent);
    }

    private List<Hospital> getSimulatedHospitals() {
        List<Hospital> list = new ArrayList<>();
        list.add(new Hospital(
            "District Government Hospital",
            "ಜಿಲ್ಲಾ ಸರ್ಕಾರಿ ಆಸ್ಪತ್ರೆ",
            "Main Road, Near Bus Stand",
            "08192-234567",
            1.2, "Government"
        ));
        list.add(new Hospital(
            "Primary Health Centre",
            "ಪ್ರಾಥಮಿಕ ಆರೋಗ್ಯ ಕೇಂದ್ರ",
            "Market Road, Taluk Office Area",
            "08192-245678",
            2.8, "PHC"
        ));
        list.add(new Hospital(
            "Community Health Centre",
            "ಸಮುದಾಯ ಆರೋಗ್ಯ ಕೇಂದ್ರ",
            "Bypass Road, Near KSRTC Depot",
            "08192-256789",
            4.5, "CHC"
        ));
        return list;
    }

    // Inner Adapter
    static class HospitalAdapter extends RecyclerView.Adapter<HospitalAdapter.HospitalViewHolder> {
        private final List<Hospital> hospitals;

        HospitalAdapter(List<Hospital> hospitals) { this.hospitals = hospitals; }

        @NonNull
        @Override
        public HospitalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_hospital, parent, false);
            return new HospitalViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull HospitalViewHolder holder, int position) {
            Hospital h = hospitals.get(position);
            holder.tvRank.setText("#" + (position + 1));
            holder.tvName.setText(h.getName());
            holder.tvNameKannada.setText(h.getNameKannada());
            holder.tvAddress.setText("📍 " + h.getAddress());
            holder.tvDistance.setText("📏 " + h.getDistanceKm() + " km away");
            holder.tvType.setText(h.getType());
            holder.btnCall.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_DIAL,
                        Uri.parse("tel:" + h.getPhone()));
                v.getContext().startActivity(intent);
            });
        }

        @Override
        public int getItemCount() { return hospitals.size(); }

        static class HospitalViewHolder extends RecyclerView.ViewHolder {
            TextView tvRank, tvName, tvNameKannada, tvAddress, tvDistance, tvType;
            Button btnCall;

            HospitalViewHolder(View view) {
                super(view);
                tvRank = view.findViewById(R.id.tv_hospital_rank);
                tvName = view.findViewById(R.id.tv_hospital_name);
                tvNameKannada = view.findViewById(R.id.tv_hospital_kannada);
                tvAddress = view.findViewById(R.id.tv_hospital_address);
                tvDistance = view.findViewById(R.id.tv_hospital_distance);
                tvType = view.findViewById(R.id.tv_hospital_type);
                btnCall = view.findViewById(R.id.btn_hospital_call);
            }
        }
    }
}
