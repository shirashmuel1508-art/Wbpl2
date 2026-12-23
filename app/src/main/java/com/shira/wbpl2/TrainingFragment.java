package com.shira.wbpl2;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CalendarView;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.shira.wbpl2.modal.Training;
import com.shira.wbpl2.modal.Game;

import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class TrainingFragment extends Fragment {

    private CalendarView calendarView;
    private TextView selectedDate;
    private TextView noEventsText;
    private LinearLayout eventsContainer;

    private Button btnAddTraining;
    private Button btnAddGame;

    private boolean isCoach;

    private final Calendar selectedCalendar =
            Calendar.getInstance();

    private static final ArrayList<Training> trainings =
            new ArrayList<>();

    private static final ArrayList<Game> games =
            new ArrayList<>();

    private static boolean dataCreated = false;

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_training,
                container,
                false
        );

        calendarView = view.findViewById(R.id.calendarView);
        selectedDate = view.findViewById(R.id.selectedDate);
        noEventsText = view.findViewById(R.id.noEventsText);
        eventsContainer = view.findViewById(R.id.eventsContainer);

        btnAddTraining = view.findViewById(R.id.btnAddTraining);
        btnAddGame = view.findViewById(R.id.btnAddGame);

        String role = requireActivity()
                .getIntent().getStringExtra("role");

        isCoach = "coach".equals(role);

        btnAddTraining.setVisibility(
                isCoach ? View.VISIBLE : View.GONE
        );

        btnAddGame.setVisibility(
                isCoach ? View.VISIBLE : View.GONE
        );

        btnAddTraining.setOnClickListener(v ->
                showTrainingDialog(null));

        btnAddGame.setOnClickListener(v ->
                showGameDialog(null));

        if (!dataCreated) {
            createExampleData();
            dataCreated = true;
        }

        selectedCalendar.setTimeInMillis(
                calendarView.getDate()
        );

        showDate(selectedCalendar);

        calendarView.setOnDateChangeListener(
                (calendarWidget, year, month, day) -> {

                    selectedCalendar.set(year, month, day);
                    showDate(selectedCalendar);
                });

        return view;
    }

    // Example data

    private void createExampleData() {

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
                "19:00",
                "מכבי תל אביב",
                "אולם ביתי",
                0,
                0,
                false
        ));
    }

    // Date and time

    private String formatDate(Calendar calendar) {

        return new SimpleDateFormat(
                "dd/MM/yyyy",
                Locale.US
        ).format(calendar.getTime());
    }

    private String formatTime(Calendar calendar) {

        return new SimpleDateFormat(
                "HH:mm",
                Locale.US
        ).format(calendar.getTime());
    }

    private String getGameTime(Game game) {

        String time = game.getTime();

        if (time == null || time.isEmpty()) {
            return "טרם נקבעה";
        }

        return time;
    }

    private String getGameResult(Game game) {

        if (game.getOurScore() > game.getOpponentScore()) {
            return "ניצחון";
        }

        if (game.getOurScore() < game.getOpponentScore()) {
            return "הפסד";
        }

        return "שוויון";
    }

    // Display selected date

    private void showDate(Calendar calendar) {

        String date = formatDate(calendar);

        selectedDate.setText(
                "הפעילויות בתאריך " + date
        );

        eventsContainer.removeAllViews();

        boolean found = false;

        // Display trainings

        for (Training training : trainings) {

            if (date.equals(training.getDate())) {

                TextView card = addEventCard(
                        "אימון קבוצתי\n\n" +
                                "שעה: " + training.getTime() + "\n" +
                                "מיקום: " + training.getLocation() + "\n" +
                                "ציוד: " + training.getEquipment() + "\n" +
                                "יעד: " + training.getGoal() +
                                (isCoach
                                        ? "\n\nלחצי לניהול האימון"
                                        : ""),

                        R.drawable.card_purple
                );

                if (isCoach) {

                    card.setOnClickListener(v ->
                            showManageTrainingDialog(training));
                }

                found = true;
            }
        }

        // Display games

        for (Game game : games) {

            if (date.equals(game.getDate())) {

                String result = "";

                if (game.isFinished()) {

                    result = "\n\nתוצאה סופית: " +
                            game.getOurScore() + " : " +
                            game.getOpponentScore() +
                            "\n" + getGameResult(game);

                } else if (game.getOurScore() > 0 ||
                        game.getOpponentScore() > 0) {

                    result = "\nתוצאה נוכחית: " +
                            game.getOurScore() + " : " +
                            game.getOpponentScore();
                }

                TextView card = addEventCard(
                        "משחק ליגה\n\n" +
                                "שעה: " + getGameTime(game) + "\n" +
                                "יריבה: " + game.getOpponentTeam() + "\n" +
                                "מיקום: " + game.getLocation() +
                                result +
                                (isCoach
                                        ? "\n\nלחצי לניהול המשחק"
                                        : ""),

                        R.drawable.card_white
                );

                if (isCoach) {

                    card.setOnClickListener(v ->
                            showManageGameDialog(game));
                }

                found = true;
            }
        }

        if (!found) {

            if (noEventsText.getParent() == null) {
                eventsContainer.addView(noEventsText);
            }

            noEventsText.setText(
                    "אין פעילויות בתאריך זה"
            );

            noEventsText.setVisibility(View.VISIBLE);

        } else {

            noEventsText.setVisibility(View.GONE);
        }
    }

    // Create event card

    private TextView addEventCard(String text,
                                  int background) {

        TextView card = new TextView(requireContext());

        card.setText(text);
        card.setTextSize(16);
        card.setTextColor(Color.parseColor("#59416F"));
        card.setBackgroundResource(background);
        card.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        int padding = (int) (
                16 * getResources()
                        .getDisplayMetrics().density
        );

        card.setPadding(
                padding,
                padding,
                padding,
                padding
        );

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.bottomMargin = padding;

        card.setLayoutParams(params);

        eventsContainer.addView(card);

        return card;
    }

    // Manage training

    private void showManageTrainingDialog(Training training) {

        if (!isCoach) {
            return;
        }

        View dialogView = LayoutInflater
                .from(requireContext())
                .inflate(
                        R.layout.dialog_manage_training,
                        null
                );

        AlertDialog dialog =
                new AlertDialog.Builder(requireContext())
                        .setView(dialogView)
                        .create();

        TextView trainingDetails =
                dialogView.findViewById(R.id.trainingDetails);

        Button btnEditTraining =
                dialogView.findViewById(R.id.btnEditTraining);

        Button btnDeleteTraining =
                dialogView.findViewById(R.id.btnDeleteTraining);

        TextView btnCancelManage =
                dialogView.findViewById(R.id.btnCancelManage);

        trainingDetails.setText(
                "תאריך: " + training.getDate() + "\n" +
                        "שעה: " + training.getTime() + "\n" +
                        "מיקום: " + training.getLocation() + "\n" +
                        "ציוד: " + training.getEquipment() + "\n" +
                        "מטרה: " + training.getGoal()
        );

        btnEditTraining.setOnClickListener(v -> {

            dialog.dismiss();
            showTrainingDialog(training);
        });

        btnDeleteTraining.setOnClickListener(v -> {

            new AlertDialog.Builder(requireContext())
                    .setTitle("מחיקת אימון")
                    .setMessage(
                            "האם את בטוחה שברצונך למחוק את האימון?"
                    )
                    .setPositiveButton("מחיקה", (d, which) -> {

                        trainings.remove(training);

                        showDate(selectedCalendar);

                        dialog.dismiss();

                        Toast.makeText(
                                requireContext(),
                                "האימון נמחק בהצלחה",
                                Toast.LENGTH_SHORT
                        ).show();
                    })
                    .setNegativeButton("ביטול", null)
                    .show();
        });

        btnCancelManage.setOnClickListener(v ->
                dialog.dismiss());

        dialog.show();
    }

    // Add or edit training

    private void showTrainingDialog(Training existingTraining) {

        if (!isCoach) {
            return;
        }

        View dialogView = LayoutInflater
                .from(requireContext())
                .inflate(
                        R.layout.dialog_add_training,
                        null
                );

        AlertDialog dialog =
                new AlertDialog.Builder(requireContext())
                        .setView(dialogView)
                        .create();

        Button btnSelectDate =
                dialogView.findViewById(R.id.btnSelectDate);

        Button btnSelectTime =
                dialogView.findViewById(R.id.btnSelectTime);

        Button btnSaveTraining =
                dialogView.findViewById(R.id.btnSaveTraining);

        EditText editLocation =
                dialogView.findViewById(R.id.editLocation);

        EditText editEquipment =
                dialogView.findViewById(R.id.editEquipment);

        EditText editGoal =
                dialogView.findViewById(R.id.editGoal);

        TextView btnCancel =
                dialogView.findViewById(R.id.btnCancel);

        TextView dialogTitle =
                dialogView.findViewById(R.id.dialogTitle);

        Calendar trainingCalendar =
                (Calendar) selectedCalendar.clone();

        final boolean[] dateSelected = {false};
        final boolean[] timeSelected = {false};

        if (existingTraining != null) {

            dialogTitle.setText("עריכת אימון");
            btnSaveTraining.setText("שמירת שינויים");

            editLocation.setText(existingTraining.getLocation());
            editEquipment.setText(existingTraining.getEquipment());
            editGoal.setText(existingTraining.getGoal());

            loadDateAndTime(
                    existingTraining.getDate(),
                    existingTraining.getTime(),
                    trainingCalendar,
                    btnSelectDate,
                    btnSelectTime,
                    dateSelected,
                    timeSelected
            );
        }

        setupDatePicker(
                btnSelectDate,
                trainingCalendar,
                dateSelected
        );

        setupTimePicker(
                btnSelectTime,
                trainingCalendar,
                timeSelected
        );

        btnSaveTraining.setOnClickListener(v -> {

            String date = formatDate(trainingCalendar);
            String time = formatTime(trainingCalendar);

            String location =
                    editLocation.getText().toString().trim();

            String equipment =
                    editEquipment.getText().toString().trim();

            String goal =
                    editGoal.getText().toString().trim();

            if (!dateSelected[0] ||
                    !timeSelected[0] ||
                    location.isEmpty() ||
                    equipment.isEmpty() ||
                    goal.isEmpty()) {

                Toast.makeText(
                        requireContext(),
                        "יש למלא את כל פרטי האימון",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if (existingTraining == null) {

                trainings.add(new Training(
                        date,
                        time,
                        location,
                        equipment,
                        goal,
                        false,
                        null
                ));

            } else {

                existingTraining.setDate(date);
                existingTraining.setTime(time);
                existingTraining.setLocation(location);
                existingTraining.setEquipment(equipment);
                existingTraining.setGoal(goal);
            }

            updateCalendar(trainingCalendar);

            Toast.makeText(
                    requireContext(),
                    existingTraining == null
                            ? "האימון נשמר בהצלחה"
                            : "השינויים נשמרו בהצלחה",
                    Toast.LENGTH_SHORT
            ).show();

            dialog.dismiss();
        });

        btnCancel.setOnClickListener(v ->
                dialog.dismiss());

        dialog.show();
    }

    // Manage game

    private void showManageGameDialog(Game game) {

        if (!isCoach) {
            return;
        }

        View dialogView = LayoutInflater
                .from(requireContext())
                .inflate(
                        R.layout.dialog_manage_game,
                        null
                );

        AlertDialog dialog =
                new AlertDialog.Builder(requireContext())
                        .setView(dialogView)
                        .create();

        TextView gameDetails =
                dialogView.findViewById(R.id.gameDetails);

        Button btnEditGame =
                dialogView.findViewById(R.id.btnEditGame);

        Button btnUpdateScore =
                dialogView.findViewById(R.id.btnUpdateScore);

        Button btnDeleteGame =
                dialogView.findViewById(R.id.btnDeleteGame);

        TextView btnCancelManageGame =
                dialogView.findViewById(R.id.btnCancelManageGame);

        String status;

        if (game.isFinished()) {

            status = "תוצאה סופית: " +
                    game.getOurScore() + " : " +
                    game.getOpponentScore() +
                    "\n" + getGameResult(game);

        } else {

            status = "המשחק טרם סומן כהסתיים";

            if (game.getOurScore() > 0 ||
                    game.getOpponentScore() > 0) {

                status += "\nתוצאה נוכחית: " +
                        game.getOurScore() + " : " +
                        game.getOpponentScore();
            }
        }

        gameDetails.setText(
                "משחק נגד " + game.getOpponentTeam() + "\n\n" +
                        "תאריך: " + game.getDate() + "\n" +
                        "שעה: " + getGameTime(game) + "\n" +
                        "מיקום: " + game.getLocation() + "\n\n" +
                        status
        );

        // Edit game

        btnEditGame.setOnClickListener(v -> {

            dialog.dismiss();

            showGameDialog(game);
        });

        // Update score

        btnUpdateScore.setOnClickListener(v -> {

            dialog.dismiss();

            showUpdateScoreDialog(game);
        });

        // Delete game

        btnDeleteGame.setOnClickListener(v -> {

            new AlertDialog.Builder(requireContext())
                    .setTitle("מחיקת משחק")
                    .setMessage(
                            "האם את בטוחה שברצונך למחוק את המשחק?"
                    )
                    .setPositiveButton("מחיקה", (d, which) -> {

                        games.remove(game);

                        showDate(selectedCalendar);

                        dialog.dismiss();

                        Toast.makeText(
                                requireContext(),
                                "המשחק נמחק בהצלחה",
                                Toast.LENGTH_SHORT
                        ).show();
                    })
                    .setNegativeButton("ביטול", null)
                    .show();
        });

        btnCancelManageGame.setOnClickListener(v ->
                dialog.dismiss());

        dialog.show();
    }

    // Add or edit game

    private void showGameDialog(Game existingGame) {

        if (!isCoach) {
            return;
        }

        View dialogView = LayoutInflater
                .from(requireContext())
                .inflate(
                        R.layout.dialog_add_game,
                        null
                );

        AlertDialog dialog =
                new AlertDialog.Builder(requireContext())
                        .setView(dialogView)
                        .create();

        TextView gameDialogTitle =
                dialogView.findViewById(R.id.gameDialogTitle);

        Button btnSelectGameDate =
                dialogView.findViewById(R.id.btnSelectGameDate);

        Button btnSelectGameTime =
                dialogView.findViewById(R.id.btnSelectGameTime);

        Button btnSaveGame =
                dialogView.findViewById(R.id.btnSaveGame);

        EditText editOpponentTeam =
                dialogView.findViewById(R.id.editOpponentTeam);

        EditText editGameLocation =
                dialogView.findViewById(R.id.editGameLocation);

        TextView btnCancelGame =
                dialogView.findViewById(R.id.btnCancelGame);

        Calendar gameCalendar =
                (Calendar) selectedCalendar.clone();

        final boolean[] dateSelected = {false};
        final boolean[] timeSelected = {false};

        // Edit existing game

        if (existingGame != null) {

            gameDialogTitle.setText("עריכת משחק");

            btnSaveGame.setText("שמירת שינויים");

            editOpponentTeam.setText(
                    existingGame.getOpponentTeam()
            );

            editGameLocation.setText(
                    existingGame.getLocation()
            );

            loadDateAndTime(
                    existingGame.getDate(),
                    existingGame.getTime(),
                    gameCalendar,
                    btnSelectGameDate,
                    btnSelectGameTime,
                    dateSelected,
                    timeSelected
            );
        }

        setupDatePicker(
                btnSelectGameDate,
                gameCalendar,
                dateSelected
        );

        setupTimePicker(
                btnSelectGameTime,
                gameCalendar,
                timeSelected
        );

        // Save game

        btnSaveGame.setOnClickListener(v -> {

            String date = formatDate(gameCalendar);
            String time = formatTime(gameCalendar);

            String opponent =
                    editOpponentTeam.getText().toString().trim();

            String location =
                    editGameLocation.getText().toString().trim();

            if (!dateSelected[0] ||
                    !timeSelected[0] ||
                    opponent.isEmpty() ||
                    location.isEmpty()) {

                Toast.makeText(
                        requireContext(),
                        "יש למלא את כל פרטי המשחק",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            if (existingGame == null) {

                games.add(new Game(
                        date,
                        time,
                        opponent,
                        location,
                        0,
                        0,
                        false
                ));

            } else {

                existingGame.setDate(date);
                existingGame.setTime(time);
                existingGame.setOpponentTeam(opponent);
                existingGame.setLocation(location);
            }

            updateCalendar(gameCalendar);

            Toast.makeText(
                    requireContext(),
                    existingGame == null
                            ? "המשחק נשמר בהצלחה"
                            : "השינויים נשמרו בהצלחה",
                    Toast.LENGTH_SHORT
            ).show();

            dialog.dismiss();
        });

        btnCancelGame.setOnClickListener(v ->
                dialog.dismiss());

        dialog.show();
    }

    // Update game score

    private void showUpdateScoreDialog(Game game) {

        if (!isCoach) {
            return;
        }

        View dialogView = LayoutInflater
                .from(requireContext())
                .inflate(
                        R.layout.dialog_update_score,
                        null
                );

        AlertDialog dialog =
                new AlertDialog.Builder(requireContext())
                        .setView(dialogView)
                        .create();

        TextView scoreGameTitle =
                dialogView.findViewById(R.id.scoreGameTitle);

        TextView scoreOpponentName =
                dialogView.findViewById(R.id.scoreOpponentName);

        EditText editOurScore =
                dialogView.findViewById(R.id.editOurScore);

        EditText editOpponentScore =
                dialogView.findViewById(R.id.editOpponentScore);

        CheckBox checkGameFinished =
                dialogView.findViewById(R.id.checkGameFinished);

        Button btnSaveScore =
                dialogView.findViewById(R.id.btnSaveScore);

        TextView btnCancelScore =
                dialogView.findViewById(R.id.btnCancelScore);

        scoreGameTitle.setText(
                game.getDate() + " | " + game.getLocation()
        );

        scoreOpponentName.setText(
                game.getOpponentTeam()
        );

        editOurScore.setText(
                String.valueOf(game.getOurScore())
        );

        editOpponentScore.setText(
                String.valueOf(game.getOpponentScore())
        );

        checkGameFinished.setChecked(
                game.isFinished()
        );

        btnSaveScore.setOnClickListener(v -> {

            String ourScoreText =
                    editOurScore.getText().toString().trim();

            String opponentScoreText =
                    editOpponentScore.getText().toString().trim();

            if (ourScoreText.isEmpty() ||
                    opponentScoreText.isEmpty()) {

                Toast.makeText(
                        requireContext(),
                        "יש להזין את שתי התוצאות",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            try {

                int ourScore =
                        Integer.parseInt(ourScoreText);

                int opponentScore =
                        Integer.parseInt(opponentScoreText);

                if (ourScore < 0 || opponentScore < 0 ||
                        ourScore > 999 || opponentScore > 999) {

                    Toast.makeText(
                            requireContext(),
                            "יש להזין תוצאה תקינה",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }

                boolean finished =
                        checkGameFinished.isChecked();

                if (finished && ourScore == opponentScore) {

                    Toast.makeText(
                            requireContext(),
                            "משחק כדורסל לא יכול להסתיים בשוויון",
                            Toast.LENGTH_SHORT
                    ).show();

                    return;
                }

                game.setOurScore(ourScore);
                game.setOpponentScore(opponentScore);
                game.setFinished(finished);

                showDate(selectedCalendar);

                String message = "התוצאה נשמרה בהצלחה";

                if (finished) {

                    if (ourScore > opponentScore) {
                        message = "כל הכבוד! ניצחתן!";
                    } else {
                        message = "תוצאת המשחק נשמרה";
                    }
                }

                Toast.makeText(
                        requireContext(),
                        message,
                        Toast.LENGTH_SHORT
                ).show();

                dialog.dismiss();

            } catch (NumberFormatException e) {

                Toast.makeText(
                        requireContext(),
                        "יש להזין מספרים תקינים",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });

        btnCancelScore.setOnClickListener(v ->
                dialog.dismiss());

        dialog.show();
    }

    // Shared date picker

    private void setupDatePicker(
            Button button,
            Calendar calendar,
            boolean[] selected) {

        button.setOnClickListener(v -> {

            DatePickerDialog datePicker =
                    new DatePickerDialog(
                            requireContext(),

                            (dateView, year, month, day) -> {

                                calendar.set(year, month, day);

                                button.setText(
                                        formatDate(calendar)
                                );

                                selected[0] = true;
                            },

                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)
                    );

            datePicker.show();
        });
    }

    // Shared time picker

    private void setupTimePicker(
            Button button,
            Calendar calendar,
            boolean[] selected) {

        button.setOnClickListener(v -> {

            TimePickerDialog timePicker =
                    new TimePickerDialog(
                            requireContext(),

                            (timeView, hour, minute) -> {

                                calendar.set(
                                        Calendar.HOUR_OF_DAY,
                                        hour
                                );

                                calendar.set(
                                        Calendar.MINUTE,
                                        minute
                                );

                                button.setText(
                                        formatTime(calendar)
                                );

                                selected[0] = true;
                            },

                            calendar.get(Calendar.HOUR_OF_DAY),
                            calendar.get(Calendar.MINUTE),

                            true
                    );

            timePicker.show();
        });
    }

    // Load existing date and time

    private void loadDateAndTime(
            String date,
            String time,
            Calendar calendar,
            Button dateButton,
            Button timeButton,
            boolean[] dateSelected,
            boolean[] timeSelected) {

        if (date != null && !date.isEmpty()) {

            try {

                SimpleDateFormat dateFormat =
                        new SimpleDateFormat(
                                "dd/MM/yyyy",
                                Locale.US
                        );

                dateFormat.setLenient(false);

                calendar.setTime(dateFormat.parse(date));

                dateButton.setText(formatDate(calendar));

                dateSelected[0] = true;

            } catch (ParseException e) {

                dateButton.setText("בחירת תאריך");
            }
        }

        if (time != null && !time.isEmpty()) {

            try {

                SimpleDateFormat timeFormat =
                        new SimpleDateFormat(
                                "HH:mm",
                                Locale.US
                        );

                timeFormat.setLenient(false);

                Calendar parsedTime =
                        Calendar.getInstance();

                parsedTime.setTime(timeFormat.parse(time));

                calendar.set(
                        Calendar.HOUR_OF_DAY,
                        parsedTime.get(Calendar.HOUR_OF_DAY)
                );

                calendar.set(
                        Calendar.MINUTE,
                        parsedTime.get(Calendar.MINUTE)
                );

                timeButton.setText(formatTime(calendar));

                timeSelected[0] = true;

            } catch (ParseException e) {

                timeButton.setText("בחירת שעה");
            }
        }
    }

    // Refresh calendar

    private void updateCalendar(Calendar calendar) {

        selectedCalendar.setTimeInMillis(
                calendar.getTimeInMillis()
        );

        calendarView.setDate(
                selectedCalendar.getTimeInMillis()
        );

        showDate(selectedCalendar);
    }
}


