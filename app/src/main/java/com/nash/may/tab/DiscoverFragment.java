package com.nash.may.tab;


import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class DiscoverFragment extends Fragment {
    private static final String ARG_COLOR = "color";


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {
        View view = new View(getContext());
        view.setBackgroundColor(Color.GRAY);
        return view;
    }
}
