package com.example.covidapp;

import java.util.ArrayList;
import java.util.List;

public class CovidInfoAdapter {
    private List<String> causes;
    private List<String> preventionMethods;
    private List<String> treatments;

    public CovidInfoAdapter() {
        causes = new ArrayList<>();
        preventionMethods = new ArrayList<>();
        treatments = new ArrayList<>();

        // Populate data
        causes.add("Virus transmission through respiratory droplets.");
        causes.add("Close contact with infected individuals.");

        preventionMethods.add("Wear a mask in crowded places.");
        preventionMethods.add("Maintain social distancing.");
        preventionMethods.add("Wash hands frequently with soap and water.");

        treatments.add("Rest and stay hydrated.");
        treatments.add("Use over-the-counter medications for symptoms.");
        treatments.add("Seek medical attention for severe cases.");
    }

    public List<String> getCauses() {
        return causes;
    }

    public List<String> getPreventionMethods() {
        return preventionMethods;
    }

    public List<String> getTreatments() {
        return treatments;
    }
}