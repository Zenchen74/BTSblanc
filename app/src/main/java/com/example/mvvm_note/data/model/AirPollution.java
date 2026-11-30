package com.example.mvvm_note.data.model;

import com.squareup.moshi.Json;

import java.util.List;


public class AirPollution {

    @Json(name = "list")
    private List<Mesure> list;


    public int getAqi() {
        if (list == null || list.isEmpty() || list.get(0).main == null) {
            return 0;
        }
        return list.get(0).main.aqi;
    }


    public double getPm25() {
        if (list == null || list.isEmpty() || list.get(0).components == null) {
            return 0;
        }
        return list.get(0).components.pm25;
    }



    static class Mesure {
        @Json(name = "main")
        Main main;

        @Json(name = "components")
        Components components;
    }

    static class Main {
        @Json(name = "aqi")
        int aqi;
    }

    static class Components {
        @Json(name = "pm2_5")
        double pm25;
    }
}