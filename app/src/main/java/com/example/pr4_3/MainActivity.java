package com.example.pr4_3;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvResult = findViewById(R.id.tvResult);

        Intent serviceIntent = new Intent(this, VibrationService.class);
        startService(serviceIntent);
        // Соо
        findViewById(R.id.btnAlert).setOnClickListener(v -> showAlertDialog());
        // Календарь
        findViewById(R.id.btnDate).setOnClickListener(v -> showDateDialog());
        // Часы
        findViewById(R.id.btnTime).setOnClickListener(v -> showTimeDialog());
        // Текст
        findViewById(R.id.btnCustom).setOnClickListener(v -> showCustomDialog());
    }

    private void showAlertDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Подтверждение")
                .setMessage("Вы уверены?")
                .setPositiveButton("Да", (dialog, which) -> tvResult.setText("Вы нажали ДА"))
                .setNegativeButton("Нет", (dialog, which) -> tvResult.setText("Вы нажали НЕТ"))
                .show();
    }

    private void showDateDialog() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);

        new DatePickerDialog(this, (view, year1, month1, dayOfMonth) -> {
            String date = dayOfMonth + "." + (month1 + 1) + "." + year1;
            tvResult.setText("Выбрана дата: " + date);
        }, year, month, day).show();
    }

    private void showTimeDialog() {
        Calendar cal = Calendar.getInstance();
        int hour = cal.get(Calendar.HOUR_OF_DAY);
        int minute = cal.get(Calendar.MINUTE);

        new TimePickerDialog(this, (view, hourOfDay, minute1) -> {
            String time = hourOfDay + ":" + minute1;
            tvResult.setText("Выбрано время: " + time);
        }, hour, minute, true).show();
    }

    private void showCustomDialog() {
        Dialog dialog = new Dialog(this);
        dialog.setContentView(R.layout.custom_dialog);

        EditText etInput = dialog.findViewById(R.id.etCustomInput);
        Button btnOk = dialog.findViewById(R.id.btnCustomOk);

        btnOk.setOnClickListener(v -> {
            String input = etInput.getText().toString();
            tvResult.setText("Введено: " + input);
            dialog.dismiss();
        });

        dialog.show();
    }
}