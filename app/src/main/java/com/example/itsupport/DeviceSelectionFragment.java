package com.example.itsupport;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class DeviceSelectionFragment extends Fragment {

    public DeviceSelectionFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_device_selection, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        view.findViewById(R.id.cardComputer).setOnClickListener(v -> openBookingForm(getString(R.string.device_computer_title)));
        view.findViewById(R.id.cardPhone).setOnClickListener(v -> openBookingForm(getString(R.string.device_phone_title)));
        view.findViewById(R.id.cardPrinter).setOnClickListener(v -> openBookingForm(getString(R.string.device_printer_title)));
    }

    private void openBookingForm(String deviceName) {
        BookingFormFragment fragment = BookingFormFragment.newInstance(deviceName);
        getParentFragmentManager()
                .beginTransaction()
                .setCustomAnimations(
                        android.R.anim.fade_in,
                        android.R.anim.fade_out,
                        android.R.anim.fade_in,
                        android.R.anim.fade_out
                )
                .replace(R.id.fragment_container, fragment)
                .addToBackStack(null)
                .commit();
    }
}
