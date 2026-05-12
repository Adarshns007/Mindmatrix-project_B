package com.prathamchikitse.app;

public class BannerItem {
    private final int imageResId;
    private final String title;
    private final String subtitle;
    private final int emergencyId;

    public BannerItem(int imageResId, String title, String subtitle, int emergencyId) {
        this.imageResId = imageResId;
        this.title = title;
        this.subtitle = subtitle;
        this.emergencyId = emergencyId;
    }

    public int getImageResId() { return imageResId; }
    public String getTitle() { return title; }
    public String getSubtitle() { return subtitle; }
    public int getEmergencyId() { return emergencyId; }
}
