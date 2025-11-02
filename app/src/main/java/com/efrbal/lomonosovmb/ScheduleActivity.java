package com.efrbal.lomonosovmb;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScheduleActivity extends AppCompatActivity {

    private Spinner spinnerHospital;
    private Spinner spinnerDoctor;
    private TextView tvDoctorName;
    private TextView tvDoctorSpecialty;
    private LinearLayout scheduleDaysContainer;

    // Данные для Spinner'ов
    private Map<String, List<Doctor>> hospitalDoctorsMap = new HashMap<>();
    private Map<String, Map<String, String>> doctorSchedulesMap = new HashMap<>();
    private Map<String, String> doctorSpecialtyMap = new HashMap<>();

    // Дни недели
    private String[] days = {"ПН", "ВТ", "СР", "ЧТ", "ПТ", "СБ", "ВС"};

    // Класс для хранения данных о враче
    static class Doctor {
        String name;
        String specialty;

        Doctor(String name, String specialty) {
            this.name = name;
            this.specialty = specialty;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schedule);

        // Скрываем ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        initViews();
        initData();
        setupSpinners();
    }

    private void initViews() {
        spinnerHospital = findViewById(R.id.spinner_hospital);
        spinnerDoctor = findViewById(R.id.spinner_doctor);
        tvDoctorName = findViewById(R.id.tv_doctor_name);
        tvDoctorSpecialty = findViewById(R.id.tv_doctor_specialty);
        scheduleDaysContainer = findViewById(R.id.schedule_days_container);
    }

    private void initData() {
        // Заполняем данные больниц и врачей
        initHospitalsAndDoctors();

        // Заполняем специальности врачей
        initDoctorSpecialties();

        // Заполняем расписания врачей
        initDoctorSchedules();
    }

    private void initHospitalsAndDoctors() {
        // Больницы и их врачи
        List<Doctor> anninskayaDoctors = Arrays.asList(
                new Doctor("Петров Иван Иванович", "Терапевт"),
                new Doctor("Сидорова Мария Петровна", "Педиатр")
        );

        List<Doctor> innolovoDoctors = Arrays.asList(
                new Doctor("Иванов Сергей Николаевич", "Хирург"),
                new Doctor("Фролова Ольга Дмитриевна", "Гинеколог")
        );

        List<Doctor> bolsheizhorskayaDoctors = Arrays.asList(
                new Doctor("Козлов Алексей Владимирович", "Невролог"),
                new Doctor("Смирнова Елена Викторовна", "Офтальмолог")
        );

        List<Doctor> penikovskyDoctors = Arrays.asList(
                new Doctor("Васильев Дмитрий Игоревич", "Кардиолог"),
                new Doctor("Николаева Анна Сергеевна", "Эндокринолог")
        );

        List<Doctor> villozskayaDoctors = Arrays.asList(
                new Doctor("Григорьев Павел Александрович", "Ортопед"),
                new Doctor("Тихонова Ирина Викторовна", "Дерматолог")
        );

        hospitalDoctorsMap.put("Аннинская врачебная амбулатория", anninskayaDoctors);
        hospitalDoctorsMap.put("Инноловский фельдшерско-акушерский пункт", innolovoDoctors);
        hospitalDoctorsMap.put("Большеижорская амбулатория", bolsheizhorskayaDoctors);
        hospitalDoctorsMap.put("Пениковский фельдшерско-акушерский пункт", penikovskyDoctors);
        hospitalDoctorsMap.put("Виллозская амбулатория", villozskayaDoctors);
    }

    private void initDoctorSpecialties() {
        // Специальности врачей
        doctorSpecialtyMap.put("Петров Иван Иванович", "Терапевт");
        doctorSpecialtyMap.put("Сидорова Мария Петровна", "Педиатр");
        doctorSpecialtyMap.put("Иванов Сергей Николаевич", "Хирург");
        doctorSpecialtyMap.put("Фролова Ольга Дмитриевна", "Гинеколог");
        doctorSpecialtyMap.put("Козлов Алексей Владимирович", "Невролог");
        doctorSpecialtyMap.put("Смирнова Елена Викторовна", "Офтальмолог");
        doctorSpecialtyMap.put("Васильев Дмитрий Игоревич", "Кардиолог");
        doctorSpecialtyMap.put("Николаева Анна Сергеевна", "Эндокринолог");
        doctorSpecialtyMap.put("Григорьев Павел Александрович", "Ортопед");
        doctorSpecialtyMap.put("Тихонова Ирина Викторовна", "Дерматолог");
    }

    private void initDoctorSchedules() {
        // Расписание для Петрова И.И. (работает ПН-ПТ)
        Map<String, String> petrovSchedule = new HashMap<>();
        petrovSchedule.put("ПН", "9:00-17:00");
        petrovSchedule.put("ВТ", "9:00-17:00");
        petrovSchedule.put("СР", "9:00-17:00");
        petrovSchedule.put("ЧТ", "9:00-17:00");
        petrovSchedule.put("ПТ", "9:00-17:00");
        petrovSchedule.put("СБ", "не работает");
        petrovSchedule.put("ВС", "не работает");

        // Расписание для Сидоровой М.П. (работает ПН-СБ)
        Map<String, String> sidorovaSchedule = new HashMap<>();
        sidorovaSchedule.put("ПН", "8:00-16:00");
        sidorovaSchedule.put("ВТ", "не работает");
        sidorovaSchedule.put("СР", "8:00-16:00");
        sidorovaSchedule.put("ЧТ", "8:00-16:00");
        sidorovaSchedule.put("ПТ", "8:00-16:00");
        sidorovaSchedule.put("СБ", "8:00-14:00");
        sidorovaSchedule.put("ВС", "не работает");

        // Расписание для Иванова С.Н. (работает ПН-ПТ)
        Map<String, String> ivanovSchedule = new HashMap<>();
        ivanovSchedule.put("ПН", "14:00-18:00");
        ivanovSchedule.put("ВТ", "14:00-18:00");
        ivanovSchedule.put("СР", "14:00-18:00");
        ivanovSchedule.put("ЧТ", "14:00-18:00");
        ivanovSchedule.put("ПТ", "14:00-18:00");
        ivanovSchedule.put("СБ", "не работает");
        ivanovSchedule.put("ВС", "не работает");

        // Расписание для Фроловой О.Д. (работает ПН-СБ)
        Map<String, String> frolovaSchedule = new HashMap<>();
        frolovaSchedule.put("ПН", "9:00-13:00");
        frolovaSchedule.put("ВТ", "9:00-13:00");
        frolovaSchedule.put("СР", "9:00-13:00");
        frolovaSchedule.put("ЧТ", "9:00-13:00");
        frolovaSchedule.put("ПТ", "9:00-13:00");
        frolovaSchedule.put("СБ", "10:00-12:00");
        frolovaSchedule.put("ВС", "не работает");

        // Расписание для Козлова А.В. (работает ПН-ПТ)
        Map<String, String> kozlovSchedule = new HashMap<>();
        kozlovSchedule.put("ПН", "10:00-15:00");
        kozlovSchedule.put("ВТ", "не работает");
        kozlovSchedule.put("СР", "10:00-15:00");
        kozlovSchedule.put("ЧТ", "10:00-15:00");
        kozlovSchedule.put("ПТ", "10:00-15:00");
        kozlovSchedule.put("СБ", "не работает");
        kozlovSchedule.put("ВС", "не работает");

        // Расписание для Смирновой Е.В. (работает ПН-СБ)
        Map<String, String> smirnovaSchedule = new HashMap<>();
        smirnovaSchedule.put("ПН", "11:00-16:00");
        smirnovaSchedule.put("ВТ", "11:00-16:00");
        smirnovaSchedule.put("СР", "11:00-16:00");
        smirnovaSchedule.put("ЧТ", "11:00-16:00");
        smirnovaSchedule.put("ПТ", "11:00-16:00");
        smirnovaSchedule.put("СБ", "11:00-14:00");
        smirnovaSchedule.put("ВС", "не работает");

        // Добавляем остальные расписания по аналогии
        Map<String, String> vasilievSchedule = createSchedule("ПН-ПТ", "9:00-17:00");
        Map<String, String> nikolaevaSchedule = createSchedule("ПН-СБ", "8:00-16:00");
        Map<String, String> grigorievSchedule = createSchedule("ПН-ПТ", "14:00-18:00");
        Map<String, String> tikhonovaSchedule = createSchedule("ПН-СБ", "10:00-15:00");

        // Собираем все расписания
        doctorSchedulesMap.put("Петров Иван Иванович", petrovSchedule);
        doctorSchedulesMap.put("Сидорова Мария Петровна", sidorovaSchedule);
        doctorSchedulesMap.put("Иванов Сергей Николаевич", ivanovSchedule);
        doctorSchedulesMap.put("Фролова Ольга Дмитриевна", frolovaSchedule);
        doctorSchedulesMap.put("Козлов Алексей Владимирович", kozlovSchedule);
        doctorSchedulesMap.put("Смирнова Елена Викторовна", smirnovaSchedule);
        doctorSchedulesMap.put("Васильев Дмитрий Игоревич", vasilievSchedule);
        doctorSchedulesMap.put("Николаева Анна Сергеевна", nikolaevaSchedule);
        doctorSchedulesMap.put("Григорьев Павел Александрович", grigorievSchedule);
        doctorSchedulesMap.put("Тихонова Ирина Викторовна", tikhonovaSchedule);
    }

    private Map<String, String> createSchedule(String daysPattern, String time) {
        Map<String, String> schedule = new HashMap<>();
        String[] allDays = {"ПН", "ВТ", "СР", "ЧТ", "ПТ", "СБ", "ВС"};

        for (String day : allDays) {
            if (daysPattern.equals("ПН-ПТ") && (day.equals("СБ") || day.equals("ВС"))) {
                schedule.put(day, "не работает");
            } else if (daysPattern.equals("ПН-СБ") && day.equals("ВС")) {
                schedule.put(day, "не работает");
            } else {
                schedule.put(day, time);
            }
        }
        return schedule;
    }

    private void setupSpinners() {
        // Настраиваем Spinner больниц
        List<String> hospitals = new ArrayList<>(hospitalDoctorsMap.keySet());
        ArrayAdapter<String> hospitalAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, hospitals);
        hospitalAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerHospital.setAdapter(hospitalAdapter);

        // Обработчик выбора больницы
        spinnerHospital.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedHospital = (String) parent.getItemAtPosition(position);
                updateDoctorsSpinner(selectedHospital);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Обработчик выбора врача
        spinnerDoctor.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Doctor selectedDoctor = (Doctor) parent.getItemAtPosition(position);
                updateDoctorSchedule(selectedDoctor);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Выбираем первую больницу по умолчанию
        if (!hospitals.isEmpty()) {
            spinnerHospital.setSelection(0);
        }
    }

    private void updateDoctorsSpinner(String hospital) {
        List<Doctor> doctors = hospitalDoctorsMap.get(hospital);
        if (doctors != null) {
            ArrayAdapter<Doctor> doctorAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, doctors);
            doctorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerDoctor.setAdapter(doctorAdapter);

            if (!doctors.isEmpty()) {
                spinnerDoctor.setSelection(0);
            }
        }
    }

    private void updateDoctorSchedule(Doctor doctor) {
        tvDoctorName.setText(doctor.name);
        tvDoctorSpecialty.setText(doctor.specialty);

        // Очищаем предыдущее расписание
        scheduleDaysContainer.removeAllViews();

        // Получаем расписание врача
        Map<String, String> schedule = doctorSchedulesMap.get(doctor.name);
        if (schedule != null) {
            createScheduleDays(schedule);
        }
    }

    private void createScheduleDays(Map<String, String> schedule) {
        for (String day : days) {
            final String currentDay = day;
            String time = schedule.get(day);
            if (time == null) {
                time = "не работает";
            }
            final String currentTime = time;

            // Создаем контейнер для дня и времени
            LinearLayout dayLayout = new LinearLayout(this);
            dayLayout.setLayoutParams(new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            ));
            dayLayout.setOrientation(LinearLayout.HORIZONTAL);
            dayLayout.setPadding(dpToPx(8), dpToPx(8), dpToPx(8), dpToPx(8));
            dayLayout.setBackgroundResource(R.drawable.schedule_border);
            dayLayout.setWeightSum(2f);

            // День недели
            TextView dayView = new TextView(this);
            dayView.setText(currentDay);
            dayView.setTextSize(16);
            dayView.setTypeface(null, android.graphics.Typeface.BOLD);
            dayView.setTextColor(ContextCompat.getColor(this, R.color.black));
            dayView.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);

            LinearLayout.LayoutParams dayParams = new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f
            );
            dayView.setLayoutParams(dayParams);

            // Время работы
            TextView timeView = new TextView(this);
            timeView.setText(currentTime);
            timeView.setTextSize(16);
            timeView.setTextColor(ContextCompat.getColor(this, R.color.black));
            timeView.setGravity(Gravity.END | Gravity.CENTER_VERTICAL);

            LinearLayout.LayoutParams timeParams = new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f
            );
            timeView.setLayoutParams(timeParams);

            // Устанавливаем цвет фона в зависимости от времени работы
            if (currentTime.equals("не работает")) {
                // Для выходных дней - синий цвет
                if (currentDay.equals("СБ") || currentDay.equals("ВС")) {
                    dayLayout.setBackgroundColor(Color.parseColor("#BBDEFB")); // светло-синий
                } else {
                    dayLayout.setBackgroundColor(Color.parseColor("#FFCDD2")); // светло-красный
                }
            } else {
                dayLayout.setBackgroundColor(Color.parseColor("#C8E6C9")); // светло-зеленый
            }

            // Добавляем элементы в контейнер
            dayLayout.addView(dayView);
            dayLayout.addView(timeView);

            // Делаем кликабельным
            dayLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String message = currentDay + ": " + currentTime;
                    if (!currentTime.equals("не работает")) {
                        message += "\n(Нажмите для записи)";
                        // Здесь можно добавить логику записи на прием
                    }
                    Toast.makeText(ScheduleActivity.this, message, Toast.LENGTH_SHORT).show();
                }
            });

            // Добавляем в контейнер расписания
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
            layoutParams.setMargins(0, 0, 0, dpToPx(4));
            dayLayout.setLayoutParams(layoutParams);

            scheduleDaysContainer.addView(dayLayout);
        }
    }

    private int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}