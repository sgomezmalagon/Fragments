package com.example.fragmentos;  // <--- Línea obligatoria

import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class SecondFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        TextView textView = new TextView(getActivity());
        textView.setText("Estás en el Second Fragment");
        textView.setTextSize(24);
        textView.setGravity(Gravity.CENTER);
        return textView;
    }
}
