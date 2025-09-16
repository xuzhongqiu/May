package com.nash.may.tab;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

public class HomePagerAdapter extends FragmentPagerAdapter {

    public HomePagerAdapter(@NonNull FragmentManager fm) {
        super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
    }

    @Override
    public int getCount() {
        return 3;          // 3 个 tab
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0:
                return new PageFragment();      // 首页
            case 1:
                return new DiscoverFragment();  // 发现
            case 2:
                return new MineFragment();      // 我的
            default:
                throw new IllegalArgumentException("no fragment for position " + position);
        }
    }

    /* 可选：给 TabLayout 提供页面标题 */
    @Override
    public CharSequence getPageTitle(int position) {
        switch (position) {
            case 0: return "首页";
            case 1: return "发现";
            case 2: return "我的";
            default: return "";
        }
    }
}