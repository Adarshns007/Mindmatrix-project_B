package com.prathamchikitse.app;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private EmergencyAdapter adapter;
    private List<EmergencyItem> allItems;
    private EditText searchBar;
    private ViewPager2 viewPager2;
    private LinearLayout layoutSliderIndicators;
    private Handler sliderHandler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Using the redesigned layout
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.rv_emergencies);
        searchBar = findViewById(R.id.et_search);
        viewPager2 = findViewById(R.id.viewPagerImageSlider);
        layoutSliderIndicators = findViewById(R.id.layoutSliderIndicators);
        ExtendedFloatingActionButton fabHospital = findViewById(R.id.fab_hospital);

        setupSlider();

        allItems = EmergencyData.getAllEmergencies();

        adapter = new EmergencyAdapter(allItems, item -> {
            Intent intent = new Intent(MainActivity.this, EmergencyDetailActivity.class);
            intent.putExtra("emergency_id", item.getId());
            startActivity(intent);
        });

        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(adapter);
        // Important for smooth scrolling inside NestedScrollView
        recyclerView.setNestedScrollingEnabled(false);

        searchBar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterEmergencies(s.toString());
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        fabHospital.setOnClickListener(v ->
            startActivity(new Intent(MainActivity.this, HospitalFinderActivity.class))
        );
    }

    private void setupSlider() {
        List<BannerItem> bannerItems = new ArrayList<>();
        bannerItems.add(new BannerItem(R.drawable.banner_cpr, "Heart Attack / CPR", "Learn life-saving chest compressions.", 2));
        bannerItems.add(new BannerItem(R.drawable.banner_burn, "Burn Treatment", "Immediate steps for fire and steam burns.", 4));
        bannerItems.add(new BannerItem(R.drawable.banner_snake, "Snake Bite Safety", "Stay calm and identify the treatment.", 1));
        bannerItems.add(new BannerItem(R.drawable.banner_stroke, "Stroke - Think FAST", "Recognize signs and act quickly.", 18));

        SliderAdapter sliderAdapter = new SliderAdapter(bannerItems, item -> {
            Intent intent = new Intent(MainActivity.this, EmergencyDetailActivity.class);
            intent.putExtra("emergency_id", item.getEmergencyId());
            startActivity(intent);
        });

        viewPager2.setAdapter(sliderAdapter);
        
        viewPager2.setClipToPadding(false);
        viewPager2.setClipChildren(false);
        viewPager2.setOffscreenPageLimit(3);
        
        // Custom transformation for a smoother "peek" effect
        viewPager2.setPageTransformer((page, position) -> {
            float r = 1 - Math.abs(position);
            page.setScaleY(0.85f + r * 0.15f);
        });

        setupSliderIndicators(bannerItems.size());
        setCurrentSliderIndicator(0);

        viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                setCurrentSliderIndicator(position);
                sliderHandler.removeCallbacks(sliderRunnable);
                sliderHandler.postDelayed(sliderRunnable, 5000); // 5 seconds auto-scroll
            }
        });
    }

    private void setupSliderIndicators(int count) {
        layoutSliderIndicators.removeAllViews(); // Clear existing indicators
        ImageView[] indicators = new ImageView[count];
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT
        );
        layoutParams.setMargins(8, 0, 8, 0);
        for (int i = 0; i < indicators.length; i++) {
            indicators[i] = new ImageView(this);
            indicators[i].setImageDrawable(ContextCompat.getDrawable(
                    this,
                    R.drawable.dot_inactive
            ));
            indicators[i].setLayoutParams(layoutParams);
            layoutSliderIndicators.addView(indicators[i]);
        }
    }

    private void setCurrentSliderIndicator(int index) {
        int childCount = layoutSliderIndicators.getChildCount();
        for (int i = 0; i < childCount; i++) {
            ImageView imageView = (ImageView) layoutSliderIndicators.getChildAt(i);
            if (i == index) {
                imageView.setImageDrawable(ContextCompat.getDrawable(
                        this,
                        R.drawable.dot_active
                ));
            } else {
                imageView.setImageDrawable(ContextCompat.getDrawable(
                        this,
                        R.drawable.dot_inactive
                ));
            }
        }
    }

    private Runnable sliderRunnable = new Runnable() {
        @Override
        public void run() {
            if (viewPager2.getAdapter() != null) {
                int nextItem = viewPager2.getCurrentItem() + 1;
                if (nextItem >= viewPager2.getAdapter().getItemCount()) {
                    nextItem = 0;
                }
                viewPager2.setCurrentItem(nextItem);
            }
        }
    };

    @Override
    protected void onPause() {
        super.onPause();
        sliderHandler.removeCallbacks(sliderRunnable);
    }

    @Override
    protected void onResume() {
        super.onResume();
        sliderHandler.postDelayed(sliderRunnable, 4000);
    }

    private void filterEmergencies(String query) {
        if (query.isEmpty()) {
            adapter.updateList(allItems);
            return;
        }
        List<EmergencyItem> filtered = new ArrayList<>();
        for (EmergencyItem item : allItems) {
            if (item.getTitle().toLowerCase().contains(query.toLowerCase()) ||
                item.getTitleKannada().toLowerCase().contains(query.toLowerCase())) {
                filtered.add(item);
            }
        }
        adapter.updateList(filtered);
    }
}
