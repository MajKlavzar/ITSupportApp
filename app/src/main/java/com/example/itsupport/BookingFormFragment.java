package com.example.itsupport;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class BookingFormFragment extends Fragment {

    private static final String ARG_DEVICE_NAME = "arg_device_name";
    private String selectedDevice = "Računalnik";

    public BookingFormFragment() {
        // Required empty public constructor
    }

    public static BookingFormFragment newInstance(String deviceName) {
        BookingFormFragment fragment = new BookingFormFragment();
        Bundle args = new Bundle();
        args.putString(ARG_DEVICE_NAME, deviceName);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            selectedDevice = getArguments().getString(ARG_DEVICE_NAME, "Računalnik");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_booking_form, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView tvHeaderTitle = view.findViewById(R.id.tvHeaderTitle);
        ImageView btnBack = view.findViewById(R.id.btnBack);
        Spinner spinnerServiceType = view.findViewById(R.id.spinnerServiceType);
        View btnSubmit = view.findViewById(R.id.btnSubmit);

        EditText etName = view.findViewById(R.id.etName);
        EditText etEmail = view.findViewById(R.id.etEmail);
        EditText etPhone = view.findViewById(R.id.etPhone);
        EditText etDescription = view.findViewById(R.id.etDescription);

        // Prefill example values matching design mockup
        etName.setText(R.string.hint_name);
        etEmail.setText(R.string.hint_email);
        etPhone.setText(R.string.hint_phone);
        etDescription.setText(R.string.hint_description);

        tvHeaderTitle.setText(getString(R.string.booking_title_format, selectedDevice));

        btnBack.setOnClickListener(v -> getParentFragmentManager().popBackStack());

        // Setup Spinner items
        String[] services = new String[]{"Diagnostika", "Popravilo", "Nadgradnja", "Vzdrževanje"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), R.layout.spinner_item, services);
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spinnerServiceType.setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> {
            Toast.makeText(requireContext(), getString(R.string.booking_success), Toast.LENGTH_LONG).show();
            getParentFragmentManager().popBackStack();
        });
    }
}
