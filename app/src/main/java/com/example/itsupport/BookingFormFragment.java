package com.example.itsupport;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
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

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class BookingFormFragment extends Fragment {

    private static final String ARG_DEVICE_NAME = "arg_device_name";
    private String selectedDevice = "Computer";

    private final Calendar selectedCalendar = Calendar.getInstance();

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
            selectedDevice = getArguments().getString(ARG_DEVICE_NAME, "Computer");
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
        EditText etDate = view.findViewById(R.id.etDate);
        EditText etTime = view.findViewById(R.id.etTime);
        EditText etDescription = view.findViewById(R.id.etDescription);

        // Prefill example values matching design mockup
        etName.setText(R.string.hint_name);
        etEmail.setText(R.string.hint_email);
        etPhone.setText(R.string.hint_phone);
        etDescription.setText(R.string.hint_description);

        // Set default date (tomorrow) and time (10:00)
        selectedCalendar.add(Calendar.DAY_OF_MONTH, 1);
        selectedCalendar.set(Calendar.HOUR_OF_DAY, 10);
        selectedCalendar.set(Calendar.MINUTE, 0);

        updateDateLabel(etDate);
        updateTimeLabel(etTime);

        tvHeaderTitle.setText(getString(R.string.booking_title_format, selectedDevice));

        btnBack.setOnClickListener(v -> getParentFragmentManager().popBackStack());

        // Setup Date Picker
        etDate.setOnClickListener(v -> {
            int year = selectedCalendar.get(Calendar.YEAR);
            int month = selectedCalendar.get(Calendar.MONTH);
            int day = selectedCalendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    requireContext(),
                    (datePicker, selectedYear, selectedMonth, selectedDay) -> {
                        selectedCalendar.set(Calendar.YEAR, selectedYear);
                        selectedCalendar.set(Calendar.MONTH, selectedMonth);
                        selectedCalendar.set(Calendar.DAY_OF_MONTH, selectedDay);
                        updateDateLabel(etDate);
                    },
                    year, month, day
            );
            datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());
            datePickerDialog.show();
        });

        // Setup Time Picker
        etTime.setOnClickListener(v -> {
            int hour = selectedCalendar.get(Calendar.HOUR_OF_DAY);
            int minute = selectedCalendar.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    requireContext(),
                    (timePicker, selectedHour, selectedMinute) -> {
                        selectedCalendar.set(Calendar.HOUR_OF_DAY, selectedHour);
                        selectedCalendar.set(Calendar.MINUTE, selectedMinute);
                        updateTimeLabel(etTime);
                    },
                    hour, minute, true
            );
            timePickerDialog.show();
        });

        // Setup Spinner items
        String[] services = new String[]{"Diagnostics", "Repair", "Upgrade", "Maintenance"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(requireContext(), R.layout.spinner_item, services);
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spinnerServiceType.setAdapter(adapter);

        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String date = etDate.getText().toString().trim();
            String time = etTime.getText().toString().trim();
            String service = spinnerServiceType.getSelectedItem() != null ?
                    spinnerServiceType.getSelectedItem().toString() : "";

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(date) || TextUtils.isEmpty(time)) {
                Toast.makeText(requireContext(), getString(R.string.error_select_date_time), Toast.LENGTH_SHORT).show();
                return;
            }

            showConfirmationDialog(name, service, date, time);
        });
    }

    private void updateDateLabel(EditText etDate) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
        etDate.setText(dateFormat.format(selectedCalendar.getTime()));
    }

    private void updateTimeLabel(EditText etTime) {
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
        etTime.setText(timeFormat.format(selectedCalendar.getTime()));
    }

    private void showConfirmationDialog(String name, String service, String date, String time) {
        String message = getString(R.string.dialog_confirm_message, selectedDevice, name, service, date, time);

        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.dialog_confirm_title)
                .setMessage(message)
                .setPositiveButton(R.string.dialog_confirm_positive, (dialog, which) -> {
                    Toast.makeText(requireContext(), getString(R.string.booking_success), Toast.LENGTH_LONG).show();
                    getParentFragmentManager().popBackStack();
                })
                .setNegativeButton(R.string.dialog_confirm_negative, (dialog, which) -> dialog.dismiss())
                .show();
    }
}
