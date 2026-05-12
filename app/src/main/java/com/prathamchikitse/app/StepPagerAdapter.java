package com.prathamchikitse.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class StepPagerAdapter extends RecyclerView.Adapter<StepPagerAdapter.StepViewHolder> {

    private final List<EmergencyStep> steps;
    private boolean useKannada;

    public StepPagerAdapter(List<EmergencyStep> steps, boolean useKannada) {
        this.steps = steps;
        this.useKannada = useKannada;
    }

    public void setUseKannada(boolean useKannada) {
        this.useKannada = useKannada;
    }

    @NonNull
    @Override
    public StepViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_step_page, parent, false);
        return new StepViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StepViewHolder holder, int position) {
        EmergencyStep step = steps.get(position);
        holder.tvStepNumber.setText(useKannada ? "ಹಂತ " + (position + 1) : "Step " + (position + 1));
        String instruction = useKannada ? step.getInstructionKannada() : step.getInstruction();
        holder.tvInstruction.setText(instruction);
        
        // Improve typography for Kannada text to prevent overlapping and improve readability
        if (useKannada) {
            holder.tvInstruction.setLineSpacing(12, 1.5f);
            holder.tvInstruction.setLetterSpacing(0.02f);
        } else {
            holder.tvInstruction.setLineSpacing(8, 1.2f);
            holder.tvInstruction.setLetterSpacing(0f);
        }
    }

    @Override
    public int getItemCount() {
        return steps.size();
    }

    static class StepViewHolder extends RecyclerView.ViewHolder {
        TextView tvStepNumber, tvInstruction;

        StepViewHolder(View view) {
            super(view);
            tvStepNumber = view.findViewById(R.id.tv_step_number);
            tvInstruction = view.findViewById(R.id.tv_step_instruction);
        }
    }
}
