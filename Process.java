package org.example;

public class Process {

    private static int procnumber = 0;
    private String state;
    private int timeslice;
    private int arrivaltime;

    public Process(int timeslice, int arrivaltime) {
        int number = procnumber++;
        String State = "New";
        this.timeslice = timeslice;
        this.arrivaltime = arrivaltime;
    }

    public static int getProcnumber() {
        return procnumber;
    }

    public static void setProcnumber(int procnumber) {
        Process.procnumber = procnumber;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
}
