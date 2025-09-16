package com.nash.may.tab;


import android.os.Bundle;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public class PageFragment extends Fragment {
    private static final String ARG_COLOR = "color";

    public static PageFragment newInstance(@ColorRes int color) {
        Bundle args = new Bundle();
        args.putInt(ARG_COLOR, color);
        PageFragment f = new PageFragment();
        f.setArguments(args);
        return f;
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {
        View view = new View(getContext());
        view.setBackgroundResource(getArguments().getInt(ARG_COLOR));
        return view;
    }
}
