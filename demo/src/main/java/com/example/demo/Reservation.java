package com.example.demo;

import java.time.LocalDate;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public class Reservation {
    private String nomClient;
    private String telephone;
    private String email;
    
    @Min(value = 1, message = "Les numéros de chambres sont compris entre 1 à 9 uniquement.")
    @Max(value = 9, message = "Les numéros de chambres sont compris entre 1 à 9 uniquement.")
    private int numeroChambre;
    
    private String description;
    private LocalDate dateReservation;
    public Reservation(String nomClient, String telephone, String email, int numeroChambre, String description,
            LocalDate dateReservation) {
        this.nomClient = nomClient;
        this.telephone = telephone;
        this.email = email;
        this.numeroChambre = numeroChambre;
        this.description = description;
        this.dateReservation = dateReservation;
    }
    public String getNomClient() {
        return nomClient;
    }
    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }
    public String getTelephone() {
        return telephone;
    }
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public int getNumeroChambre() {
        return numeroChambre;
    }
    public void setNumeroChambre(int numeroChambre) {
        this.numeroChambre = numeroChambre;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public LocalDate getDateReservation() {
        return dateReservation;
    }
    public void setDateReservation(LocalDate dateReservation) {
        this.dateReservation = dateReservation;
    }


    
}
