package com.efrbal.lomonosovmb;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ContactsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private HospitalAdapter adapter;
    private List<Hospital> originalHospitalList;
    private EditText searchEditText;
    private static final String TAG = "ContactsActivity";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacts);

        // Скрываем ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        Log.d(TAG, "Activity created");
        setupSearch();
        setupRecyclerView();
    }

    private void setupSearch() {
        searchEditText = findViewById(R.id.et_search);

        if (searchEditText == null) {
            Log.e(TAG, "Search EditText is NULL!");
            return;
        }

        Log.d(TAG, "Search EditText found");

        searchEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                Log.d(TAG, "Text changed: " + s.toString());
                filterHospitals(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void setupRecyclerView() {
        recyclerView = findViewById(R.id.recycler_view_contacts);

        if (recyclerView == null) {
            Log.e(TAG, "RecyclerView is NULL!");
            return;
        }

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        originalHospitalList = createHospitalList();
        Log.d(TAG, "Created hospital list with " + originalHospitalList.size() + " items");

        adapter = new HospitalAdapter(originalHospitalList);

        // Обработчик клика на больницу
        adapter.setOnHospitalClickListener(new HospitalAdapter.OnHospitalClickListener() {
            @Override
            public void onHospitalClick(Hospital hospital) {
                // Показываем информацию о больнице или звоним
                showHospitalInfo(hospital);
            }
        });

        recyclerView.setAdapter(adapter);
    }

    private void filterHospitals(String searchText) {
        Log.d(TAG, "Filtering hospitals with: '" + searchText + "'");

        List<Hospital> filteredList = new ArrayList<>();

        if (searchText.isEmpty()) {
            filteredList.addAll(originalHospitalList);
            Log.d(TAG, "Empty search, showing all " + originalHospitalList.size() + " hospitals");
        } else {
            String lowerCaseQuery = searchText.toLowerCase();
            Log.d(TAG, "Search query (lowercase): '" + lowerCaseQuery + "'");

            int foundCount = 0;
            for (Hospital hospital : originalHospitalList) {
                String name = hospital.getName().toLowerCase();
                String address = hospital.getAddress().toLowerCase();
                String phone = hospital.getPhone().toLowerCase();

                // Поиск по названию, адресу и телефону
                boolean matches = name.contains(lowerCaseQuery) ||
                        address.contains(lowerCaseQuery) ||
                        phone.contains(lowerCaseQuery);

                Log.d(TAG, "Checking: '" + name + "' - matches: " + matches);

                if (matches) {
                    filteredList.add(hospital);
                    foundCount++;
                }
            }
            Log.d(TAG, "Found " + foundCount + " hospitals matching search");
        }

        adapter.updateList(filteredList);
        Log.d(TAG, "Adapter updated with " + filteredList.size() + " hospitals");
    }

    private List<Hospital> createHospitalList() {
        List<Hospital> hospitals = new ArrayList<>();

        // Получаем данные из ресурсов
        String[] names = getResources().getStringArray(R.array.hospital_names);
        String[] addresses = getResources().getStringArray(R.array.hospital_addresses);
        String[] phones = getResources().getStringArray(R.array.hospital_phones);

        // Создаем объекты Hospital
        for (int i = 0; i < names.length; i++) {
            String address = (i < addresses.length) ? addresses[i] : "";
            String phone = (i < phones.length) ? phones[i] : "";

            hospitals.add(new Hospital(names[i], address, phone));
        }

        return hospitals;
    }

    private void showHospitalInfo(Hospital hospital) {
        // Создаем диалог с подробной информацией
        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle(hospital.getName());

        String info = "📍 " + hospital.getAddress() + "\n\n";

        if (!hospital.getPhone().isEmpty()) {
            info += "📞 " + hospital.getPhone();
        } else {
            info += "📞 Телефон не указан";
        }

        builder.setMessage(info);

        // Добавляем кнопку "Закрыть"
        builder.setPositiveButton("Закрыть", new android.content.DialogInterface.OnClickListener() {
            @Override
            public void onClick(android.content.DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });

        // Добавляем кнопку "Позвонить" если есть телефон
        if (!hospital.getPhone().isEmpty()) {
            builder.setNeutralButton("Позвонить", new android.content.DialogInterface.OnClickListener() {
                @Override
                public void onClick(android.content.DialogInterface dialog, int which) {
                    makePhoneCall(hospital.getPhone());
                }
            });
        }

        // Показываем диалог
        androidx.appcompat.app.AlertDialog dialog = builder.create();
        dialog.show();

        // Делаем текст в диалоге прокручиваемым если он не помещается
        TextView messageTextView = (TextView) dialog.findViewById(android.R.id.message);
        if (messageTextView != null) {
            messageTextView.setMovementMethod(android.text.method.ScrollingMovementMethod.getInstance());
        }
    }

    private void makePhoneCall(String phoneNumber) {
        try {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + phoneNumber));
            startActivity(intent);
        } catch (Exception e) {
            Toast.makeText(this, "Не удалось совершить звонок", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}