package com.prathamchikitse.app;

import java.util.ArrayList;
import java.util.List;

public class EmergencyItem {
    private int id;
    private String title;
    private String titleKannada;
    private int iconResId;
    private String colorHex;
    private List<EmergencyStep> steps;
    private List<String> dos;
    private List<String> donts;

    public EmergencyItem(int id, String title, String titleKannada, int iconResId, String colorHex) {
        this.id = id;
        this.title = title;
        this.titleKannada = titleKannada;
        this.iconResId = iconResId;
        this.colorHex = colorHex;
        this.steps = new ArrayList<>();
        this.dos = new ArrayList<>();
        this.donts = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getTitleKannada() { return titleKannada; }
    public int getIconResId() { return iconResId; }
    public String getColorHex() { return colorHex; }
    public List<EmergencyStep> getSteps() { return steps; }
    public List<String> getDos() { return dos; }
    public List<String> getDonts() { return donts; }

    public void addStep(EmergencyStep step) { steps.add(step); }
    public void addDo(String doItem) { dos.add(doItem); }
    public void addDont(String dontItem) { donts.add(dontItem); }
}
