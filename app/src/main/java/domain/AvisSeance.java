package com.example.mvvm_note.domain;


public class AvisSeance {


    public static final int AQI_BON = 1;
    public static final int AQI_CORRECT = 2;


    public static final double TEMP_MIN_TERRE = 5.0;
    public static final double TEMP_MIN_EAU = 10.0;

    public static boolean airAcceptable(int aqi) {
        return aqi == AQI_BON || aqi == AQI_CORRECT;
    }


    public static boolean terreMaintenue(int aqi, double temperature) {
        return airAcceptable(aqi) && temperature >= TEMP_MIN_TERRE;
    }


    public static boolean eauMaintenue(int aqi, double temperature) {
        return airAcceptable(aqi) && temperature >= TEMP_MIN_EAU;
    }
}