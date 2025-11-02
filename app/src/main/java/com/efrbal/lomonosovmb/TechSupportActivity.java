package com.efrbal.lomonosovmb;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TechSupportActivity extends AppCompatActivity {

    private Spinner spinnerReason;
    private LinearLayout otherReasonContainer;
    private EditText etOtherReason;
    private EditText etProblemDescription;
    private EditText etFullName;
    private EditText etContacts;
    private Button btnSend;

    private String selectedReason = "";
    private boolean isOtherReasonSelected = false;

    // Фиксированный email адрес техподдержки
    private final String SUPPORT_EMAIL = "akis78792@gmail.com";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tech_support);

        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        initViews();
        setupSpinner();
        setupSendButton();
    }

    private void initViews() {
        spinnerReason = findViewById(R.id.spinner_reason);
        otherReasonContainer = findViewById(R.id.other_reason_container);
        etOtherReason = findViewById(R.id.et_other_reason);
        etProblemDescription = findViewById(R.id.et_problem_description);
        etFullName = findViewById(R.id.et_full_name);
        etContacts = findViewById(R.id.et_contacts);
        btnSend = findViewById(R.id.btn_send);
    }

    private void setupSpinner() {
        String[] reasons = {
                "Выберите причину",
                "Проблемы с отображением расписания",
                "Неверные данные врачей",
                "Ошибки в работе приложения",
                "Предложения по улучшению",
                "Другое"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, reasons);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerReason.setAdapter(adapter);

        spinnerReason.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    selectedReason = "";
                    isOtherReasonSelected = false;
                    otherReasonContainer.setVisibility(View.GONE);
                } else if (position == reasons.length - 1) {
                    isOtherReasonSelected = true;
                    otherReasonContainer.setVisibility(View.VISIBLE);
                    selectedReason = "";
                } else {
                    selectedReason = reasons[position];
                    isOtherReasonSelected = false;
                    otherReasonContainer.setVisibility(View.GONE);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void setupSendButton() {
        btnSend.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateForm()) {
                    sendSupportRequest();
                }
            }
        });
    }

    private boolean validateForm() {
        if (selectedReason.isEmpty() && !isOtherReasonSelected) {
            Toast.makeText(this, "Пожалуйста, выберите причину обращения", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (isOtherReasonSelected && etOtherReason.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Пожалуйста, укажите причину обращения", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (etProblemDescription.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Пожалуйста, опишите проблему", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (etFullName.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Пожалуйста, введите ваше ФИО", Toast.LENGTH_SHORT).show();
            return false;
        }

        if (etContacts.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, "Пожалуйста, введите контактные данные", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    private void sendSupportRequest() {
        String reason = isOtherReasonSelected ? etOtherReason.getText().toString().trim() : selectedReason;
        String problemDescription = etProblemDescription.getText().toString().trim();
        String fullName = etFullName.getText().toString().trim();
        String contacts = etContacts.getText().toString().trim();

        String subject = "Обращение в техподдержку Ломоносовская МБ: " + reason;
        String body = "ФИО: " + fullName +
                "\nКонтакты: " + contacts +
                "\nПричина: " + reason +
                "\n\nОписание проблемы:\n" + problemDescription +
                "\n\nДата обращения: " + java.text.DateFormat.getDateTimeInstance().format(new java.util.Date());

        // Создаем Intent для отправки email
        Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
        emailIntent.setData(Uri.parse("mailto:" + SUPPORT_EMAIL));
        emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{SUPPORT_EMAIL});
        emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject);
        emailIntent.putExtra(Intent.EXTRA_TEXT, body);

        try {
            startActivity(Intent.createChooser(emailIntent, "Отправка обращения в техподдержку..."));
            // Очищаем форму после успешного открытия почтового приложения
            clearForm();
        } catch (Exception e) {
            Toast.makeText(this, "Не найдено почтовое приложение", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearForm() {
        spinnerReason.setSelection(0);
        etOtherReason.setText("");
        etProblemDescription.setText("");
        etFullName.setText("");
        etContacts.setText("");
        otherReasonContainer.setVisibility(View.GONE);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}