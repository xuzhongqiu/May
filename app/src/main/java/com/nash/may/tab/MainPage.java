package com.nash.may.tab;

import android.os.Bundle;
import android.util.Log;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import com.google.android.material.tabs.TabLayout;
import com.nash.may.R;

public class MainPage extends AppCompatActivity {
    private static final String TAG = "MainPage";

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate() called with: savedInstanceState = [" + savedInstanceState + "]");

        setContentView(R.layout.main_page);
        TabLayout tabLayout = findViewById(R.id.tabLayout);
        ViewPager viewPager = findViewById(R.id.viewPager);

        /* 1. 设置老 ViewPager */
        viewPager.setAdapter(new HomePagerAdapter(getSupportFragmentManager()));

        /* 2. 一行代码绑定 */
        tabLayout.setupWithViewPager(viewPager);

        /* 3. 重新设置图标（setupWithViewPager 会清空 XML 的 icon）*/
        tabLayout.getTabAt(0).setIcon(R.drawable.ic_launcher_background);
        tabLayout.getTabAt(1).setIcon(R.drawable.ic_launcher_background);
        tabLayout.getTabAt(2).setIcon(R.drawable.ic_launcher_background);
    }
}