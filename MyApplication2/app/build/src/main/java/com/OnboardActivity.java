package com.tishani.myapplication2;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager;

public class OnboardActivity extends AppCompatActivity {

    private ViewPager viewPager;
    private LinearLayout dotsLayout;
    private Button nextBtn, getStartedBtn;

    private SliderAdupter sliderAdapter;
    private TextView[] dots;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Make activity full screen
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
                WindowManager.LayoutParams.FLAG_FULLSCREEN);

        setContentView(R.layout.activity_onboard);

        viewPager = findViewById(R.id.slider);
        dotsLayout = findViewById(R.id.dots);
        nextBtn = findViewById(R.id.next_btn);
        getStartedBtn = findViewById(R.id.get_started_btn);

        sliderAdapter = new SliderAdupter(this);
        viewPager.setAdapter(sliderAdapter);

        addDots(0);

        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {}

            @Override
            public void onPageSelected(int position) {
                addDots(position);

                if (position == sliderAdapter.getCount() - 1) {
                    nextBtn.setVisibility(Button.GONE);
                    getStartedBtn.setVisibility(Button.VISIBLE);
                } else {
                    nextBtn.setVisibility(Button.VISIBLE);
                    getStartedBtn.setVisibility(Button.GONE);
                }
            }

            @Override public void onPageScrollStateChanged(int state) {}
        });

        nextBtn.setOnClickListener(v -> {
            int nextPosition = viewPager.getCurrentItem() + 1;
            if (nextPosition < sliderAdapter.getCount()) {
                viewPager.setCurrentItem(nextPosition);
            }
        });

        // Navigate to LoginActivity on final button click
        getStartedBtn.setOnClickListener(v -> {
            Intent intent = new Intent(OnboardActivity.this, LoginActivity.class);
            startActivity(intent);
            finish(); // Finish onboarding so user can't return
        });
    }

    private void addDots(int position) {
        dots = new TextView[sliderAdapter.getCount()];
        dotsLayout.removeAllViews();

        for (int i = 0; i < dots.length; i++) {
            dots[i] = new TextView(this);
            dots[i].setText(Html.fromHtml("&#8226;")); // bullet dot
            dots[i].setTextSize(35);
            dots[i].setTextColor(ContextCompat.getColor(this, android.R.color.darker_gray));
            dotsLayout.addView(dots[i]);
        }

        if (dots.length > 0) {
            dots[position].setTextColor(ContextCompat.getColor(this, android.R.color.black));
        }
    }
}
