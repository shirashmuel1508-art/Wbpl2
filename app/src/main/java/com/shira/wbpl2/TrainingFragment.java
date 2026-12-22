package com.shira.wbpl2;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CalendarView;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.widget.Button;
import android.graphics.Color;

import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AlertDialog;

import com.shira.wbpl2.modal.Training;
import com.shira.wbpl2.modal.Game;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class TrainingFragment extends Fragment {

    CalendarView calendarView;
    TextView selectedDate;
    TextView noEventsText;
    LinearLayout eventsContainer;
    Button btnAddTraining;

    ArrayList<Training> trainings = new ArrayList<>();
    ArrayList<Game> games = new ArrayList<>();

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_training,
                container, false);

        calendarView = view.findViewById(R.id.calendarView);
        selectedDate = view.findViewById(R.id.selectedDate);
        noEventsText = view.findViewById(R.id.noEventsText);
        eventsContainer = view.findViewById(R.id.eventsContainer);
        btnAddTraining = view.findViewById(R.id.btnAddTraining);

        // Check user role
        String role = requireActivity()
                .getIntent().getStringExtra("role");

        if ("coach".equals(role)) {

            btnAddTraining.setVisibility(View.VISIBLE);

        } else {

            btnAddTraining.setVisibility(View.GONE);
        }

        // Create example data
        createExampleData();

        // Current date
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(calendarView.getDate());

        showDate(calendar);

        // Calendar date selection
        calendarView.setOnDateChangeListener(
                (calendarWidget, year, month, dayOfMonth) -> {

                    Calendar selected = Calendar.getInstance();

                    selected.set(year, month, dayOfMonth);

                    showDate(selected);
                });

        // Open add training dialog
        btnAddTraining.setOnClickListener(v -> {
            showAddTrainingDialog();
        });

        return view;
    }

    // Example trainings and games
    private void createExampleData() {

        trainings.clear();
        games.clear();

        trainings.add(new Training(
                "24/12/2026",
                "17:00",
                "אולם הספורט",
                "כדור, מים ונעלי כדורסל",
                "שיפור קליעות לסל",
                false,
                null
        ));

        trainings.add(new Training(
                "27/12/2026",
                "18:30",
                "אולם הספורט",
                "מים ובגדי אימון",
                "שיפור ההגנה",
                false,
                null
        ));

        games.add(new Game(
                "29/12/2026",
                "מכבי תל אביב",
                "אולם ביתי",
                0,
                0,
                false
        ));
    }

    // Display events for selected date
    private void showDate(Calendar calendar) {

        SimpleDateFormat format =
                new SimpleDateFormat("dd/MM/yyyy", Locale.US);

        String date = format.format(calendar.getTime());

        selectedDate.setText("הפעילויות בתאריך " + date);

        eventsContainer.removeAllViews();

        boolean found = false;

        // Display trainings
        for (Training training : trainings) {

            if (date.equals(training.getDate())) {

                addEventCard(
                        "אימון קבוצתי\n\n" +
                                "שעה: " + training.getTime() + "\n" +
                                "מיקום: " + training.getLocation() + "\n" +
                                "ציוד: " + training.getEquipment() + "\n" +
                                "יעד: " + training.getGoal(),
                        R.drawable.card_purple
                );

                found = true;
            }
        }

        // Display games
        for (Game game : games) {

            if (date.equals(game.getDate())) {

                addEventCard(
                        "משחק ליגה\n\n" +
                                "יריבה: " + game.getOpponentTeam() + "\n" +
                                "מיקום: " + game.getLocation(),
                        R.drawable.card_white
                );

                found = true;
            }
        }

        // No events
        if (!found) {

            if (noEventsText.getParent() == null) {
                eventsContainer.addView(noEventsText);
            }

            noEventsText.setText("אין פעילויות בתאריך זה");
            noEventsText.setVisibility(View.VISIBLE);

        } else {

            noEventsText.setVisibility(View.GONE);
        }
    }

    // Create event card
    private void addEventCard(String text, int background) {

        TextView card = new TextView(requireContext());

        card.setText(text);
        card.setTextSize(16);
        card.setTextColor(Color.parseColor("#59416F"));
        card.setBackgroundResource(background);
        card.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        int padding = (int) (16 *
                getResources().getDisplayMetrics().density);

        card.setPadding(padding, padding, padding, padding);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.bottomMargin = padding;

        card.setLayoutParams(params);

        eventsContainer.addView(card);
    }

    // Open add training dialog
    private void showAddTrainingDialog() {

        View dialogView = LayoutInflater
                .from(requireContext())
                .inflate(R.layout.dialog_add_training, null);

        AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setView(dialogView)
                .create();

        // Close dialog
        dialogView.findViewById(R.id.btnCancel)
                .setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }
}