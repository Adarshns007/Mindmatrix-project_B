package com.prathamchikitse.app;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import java.util.List;
import java.util.Locale;

public class EmergencyDetailActivity extends AppCompatActivity {

    private static final String TAG = "EmergencyDetail";
    private TextToSpeech tts;
    private boolean ttsReady = false;
    private boolean audioEnabled = false;
    private boolean useKannada = false;

    private StepPagerAdapter pagerAdapter;
    private EmergencyItem emergencyItem;
    private MaterialButton btnAudioToggle;
    private MaterialButton btnLanguageToggle;
    private ViewPager2 viewPager;
    private TextView tvStepCounter;
    private LinearProgressIndicator stepProgress;
    private LinearLayout llDos, llDonts;
    
    private final Locale KANNADA_LOCALE = new Locale("kn", "IN");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency_detail);

        int emergencyId = getIntent().getIntExtra("emergency_id", 1);
        emergencyItem = EmergencyData.getById(emergencyId);

        if (emergencyItem == null) {
            finish();
            return;
        }

        setupUI();
        initTTS();
    }

    private void setupUI() {
        View headerBar = findViewById(R.id.header_bar);
        int themeColor;
        try {
            themeColor = Color.parseColor(emergencyItem.getColorHex());
            headerBar.setBackgroundColor(themeColor);
        } catch (Exception e) {
            themeColor = Color.parseColor("#E74C3C");
            headerBar.setBackgroundColor(themeColor);
        }

        TextView tvTitle = findViewById(R.id.tv_detail_title);
        TextView tvTitleKannada = findViewById(R.id.tv_detail_kannada);
        tvTitle.setText(emergencyItem.getTitle());
        tvTitleKannada.setText(emergencyItem.getTitleKannada());

        viewPager = findViewById(R.id.viewpager_steps);
        tvStepCounter = findViewById(R.id.tv_step_counter);
        stepProgress = findViewById(R.id.step_progress);
        btnAudioToggle = findViewById(R.id.btn_audio_toggle);
        btnLanguageToggle = findViewById(R.id.btn_language_toggle);
        llDos = findViewById(R.id.ll_dos);
        llDonts = findViewById(R.id.ll_donts);
        
        // Initial audio button state
        btnAudioToggle.setEnabled(false);
        btnAudioToggle.setAlpha(0.5f);

        List<EmergencyStep> steps = emergencyItem.getSteps();
        pagerAdapter = new StepPagerAdapter(steps, useKannada);
        viewPager.setAdapter(pagerAdapter);

        // Progress bar setup
        stepProgress.setMax(steps.size());
        stepProgress.setProgress(1);

        updateStepCounter(0, steps.size());
        updatePagerHeightForChild(0);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                updateStepCounter(position, steps.size());
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.N) {
                    stepProgress.setProgress(position + 1, true);
                } else {
                    stepProgress.setProgress(position + 1);
                }
                
                if (audioEnabled) {
                    speakCurrentStep(position);
                }
                updatePagerHeightForChild(position);
            }
        });

        btnAudioToggle.setOnClickListener(v -> toggleAudio());
        btnLanguageToggle.setOnClickListener(v -> toggleLanguage());

        MaterialButton btnPrev = findViewById(R.id.btn_prev_step);
        MaterialButton btnNext = findViewById(R.id.btn_next_step);

        btnPrev.setOnClickListener(v -> {
            int curr = viewPager.getCurrentItem();
            if (curr > 0) viewPager.setCurrentItem(curr - 1);
        });

        btnNext.setOnClickListener(v -> {
            int curr = viewPager.getCurrentItem();
            if (curr < steps.size() - 1) viewPager.setCurrentItem(curr + 1);
        });

        ImageButton btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish());

        populateDosAndDonts();
    }

    private void updatePagerHeightForChild(int position) {
        viewPager.post(() -> {
            RecyclerView recyclerView = (RecyclerView) viewPager.getChildAt(0);
            if (recyclerView == null || recyclerView.getLayoutManager() == null) return;
            
            View child = recyclerView.getLayoutManager().findViewByPosition(position);
            if (child != null) {
                int wMeasureSpec = View.MeasureSpec.makeMeasureSpec(viewPager.getWidth(), View.MeasureSpec.EXACTLY);
                int hMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED);
                child.measure(wMeasureSpec, hMeasureSpec);
                if (viewPager.getLayoutParams().height != child.getMeasuredHeight()) {
                    viewPager.getLayoutParams().height = child.getMeasuredHeight();
                    viewPager.requestLayout();
                }
            }
        });
    }

    private void updateStepCounter(int pos, int total) {
        if (tvStepCounter != null) {
            tvStepCounter.post(() -> {
                if (!isFinishing()) {
                    String text = useKannada ? "ಹಂತ " + (pos + 1) + " / " + total : "Step " + (pos + 1) + " of " + total;
                    tvStepCounter.setText(text);
                }
            });
        }
    }

    private void toggleAudio() {
        if (!ttsReady) return;
        
        audioEnabled = !audioEnabled;
        updateAudioButtonUI();
        
        if (audioEnabled) {
            speakCurrentStep(viewPager.getCurrentItem());
        } else {
            if (tts != null) tts.stop();
        }
    }
    
    private void updateAudioButtonUI() {
        if (audioEnabled) {
            btnAudioToggle.setText("Audio ON");
            btnAudioToggle.setTextColor(Color.parseColor("#2E7D32"));
            btnAudioToggle.setIconTint(ColorStateList.valueOf(Color.parseColor("#2E7D32")));
        } else {
            btnAudioToggle.setText("Audio OFF");
            btnAudioToggle.setTextColor(Color.parseColor("#607D8B"));
            btnAudioToggle.setIconTint(ColorStateList.valueOf(Color.parseColor("#607D8B")));
        }
    }

    private void toggleLanguage() {
        useKannada = !useKannada;
        btnLanguageToggle.setText(useKannada ? "ಕನ್ನಡ" : "English");
        pagerAdapter.setUseKannada(useKannada);
        pagerAdapter.notifyDataSetChanged();
        updateStepCounter(viewPager.getCurrentItem(), emergencyItem.getSteps().size());
        populateDosAndDonts(); 
        
        if (audioEnabled) {
            speakCurrentStep(viewPager.getCurrentItem());
        }
    }

    private void speakCurrentStep(int position) {
        if (!ttsReady || tts == null) return;
        
        List<EmergencyStep> steps = emergencyItem.getSteps();
        if (position >= steps.size()) return;

        EmergencyStep step = steps.get(position);
        String text = useKannada ? step.getInstructionKannada() : step.getInstruction();

        Locale speechLocale = useKannada ? KANNADA_LOCALE : Locale.ENGLISH;
        int result = tts.setLanguage(speechLocale);

        if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
            Log.e(TAG, "Language not supported: " + speechLocale);
            if (useKannada) {
                Toast.makeText(this, "Kannada audio not supported on this device", Toast.LENGTH_SHORT).show();
            }
            return;
        }

        tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "step_" + position);
    }

    private void populateDosAndDonts() {
        llDos.removeAllViews();
        llDonts.removeAllViews();

        for (String doItem : emergencyItem.getDos()) {
            llDos.addView(createStyledItemView(doItem, "#2E7D32"));
        }
        for (String dontItem : emergencyItem.getDonts()) {
            llDonts.addView(createStyledItemView(dontItem, "#C62828"));
        }
    }

    private View createStyledItemView(String text, String colorHex) {
        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.HORIZONTAL);
        container.setPadding(0, 8, 0, 8);
        
        TextView bullet = new TextView(this);
        bullet.setText("•");
        bullet.setTextColor(Color.parseColor(colorHex));
        bullet.setTextSize(18f);
        bullet.setPadding(0, 0, 16, 0);
        
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextSize(16f);
        tv.setTextColor(Color.parseColor("#455A64"));
        tv.setLineSpacing(6f, 1.3f);
        
        container.addView(bullet);
        container.addView(tv);
        
        return container;
    }

    private void initTTS() {
        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                int result = tts.setLanguage(Locale.ENGLISH); // Default
                if (result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED) {
                    ttsReady = true;
                    runOnUiThread(() -> {
                        btnAudioToggle.setEnabled(true);
                        btnAudioToggle.setAlpha(1.0f);
                        Toast.makeText(this, "Audio assistance ready", Toast.LENGTH_SHORT).show();
                    });
                    
                    // Pre-check Kannada support
                    int knResult = tts.isLanguageAvailable(KANNADA_LOCALE);
                    if (knResult == TextToSpeech.LANG_NOT_SUPPORTED || knResult == TextToSpeech.LANG_MISSING_DATA) {
                        Log.w(TAG, "Kannada TTS not fully supported");
                    }
                } else {
                    Log.e(TAG, "English TTS not supported");
                    showTTSFailed();
                }
            } else {
                Log.e(TAG, "TTS Initialization failed");
                showTTSFailed();
            }
        });
    }
    
    private void showTTSFailed() {
        runOnUiThread(() -> {
            Toast.makeText(this, "Text-to-Speech initialization failed", Toast.LENGTH_LONG).show();
            btnAudioToggle.setEnabled(false);
            btnAudioToggle.setAlpha(0.3f);
        });
    }

    @Override
    protected void onStop() {
        if (tts != null) {
            tts.stop();
        }
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}
