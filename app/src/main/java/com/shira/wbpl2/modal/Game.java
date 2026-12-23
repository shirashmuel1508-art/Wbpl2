package com.shira.wbpl2.modal;

public class Game {

    private String date;
    private String time;
    private String opponentTeam;
    private String location;
    private int ourScore;
    private int opponentScore;
    private boolean finished;

    // Empty constructor
    public Game() {
    }

    // Previous constructor
    public Game(String date, String opponentTeam,
                String location, int ourScore,
                int opponentScore, boolean finished) {

        this(date, "", opponentTeam, location,
                ourScore, opponentScore, finished);
    }

    // New constructor with game time
    public Game(String date, String time,
                String opponentTeam, String location,
                int ourScore, int opponentScore,
                boolean finished) {

        this.date = date;
        this.time = time;
        this.opponentTeam = opponentTeam;
        this.location = location;
        this.ourScore = ourScore;
        this.opponentScore = opponentScore;
        this.finished = finished;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getOpponentTeam() {
        return opponentTeam;
    }

    public void setOpponentTeam(String opponentTeam) {
        this.opponentTeam = opponentTeam;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getOurScore() {
        return ourScore;
    }

    public void setOurScore(int ourScore) {
        this.ourScore = ourScore;
    }

    public int getOpponentScore() {
        return opponentScore;
    }

    public void setOpponentScore(int opponentScore) {
        this.opponentScore = opponentScore;
    }

    public boolean isFinished() {
        return finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }
}