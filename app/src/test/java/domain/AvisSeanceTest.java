package com.example.mvvm_note.domain;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class AvisSeanceTest {

    // ---------- Qualité de l'air ----------

    @Test
    public void air_bon_et_correct_sont_acceptables() {
        assertTrue(com.example.mvvm_note.domain.AvisSeance.airAcceptable(1));
        assertTrue(com.example.mvvm_note.domain.AvisSeance.airAcceptable(2));
    }

    @Test
    public void air_modere_mediocre_tres_mauvais_ne_sont_pas_acceptables() {
        assertFalse(com.example.mvvm_note.domain.AvisSeance.airAcceptable(3));
        assertFalse(com.example.mvvm_note.domain.AvisSeance.airAcceptable(4));
        assertFalse(com.example.mvvm_note.domain.AvisSeance.airAcceptable(5));
    }

    // ---------- Cas nominaux (T7 à T10) ----------

    @Test
    public void T7_air_bon_12_degres_terre_et_eau_maintenues() {
        assertTrue(com.example.mvvm_note.domain.AvisSeance.terreMaintenue(1, 12));
        assertTrue(com.example.mvvm_note.domain.AvisSeance.eauMaintenue(1, 12));
    }

    @Test
    public void T8_air_correct_7_degres_terre_maintenue_eau_annulee() {
        assertTrue(com.example.mvvm_note.domain.AvisSeance.terreMaintenue(2, 7));
        assertFalse(com.example.mvvm_note.domain.AvisSeance.eauMaintenue(2, 7));
    }

    @Test
    public void T9_air_modere_20_degres_tout_annule() {
        assertFalse(com.example.mvvm_note.domain.AvisSeance.terreMaintenue(3, 20));
        assertFalse(com.example.mvvm_note.domain.AvisSeance.eauMaintenue(3, 20));
    }

    @Test
    public void T10_air_bon_3_degres_tout_annule() {
        assertFalse(com.example.mvvm_note.domain.AvisSeance.terreMaintenue(1, 3));
        assertFalse(com.example.mvvm_note.domain.AvisSeance.eauMaintenue(1, 3));
    }

    // ---------- Valeurs limites (T11, T12) ----------

    @Test
    public void T11_terre_maintenue_a_5_degres_pile() {
        assertTrue(com.example.mvvm_note.domain.AvisSeance.terreMaintenue(1, 5.0));
    }

    @Test
    public void T11_terre_annulee_a_4_9_degres() {
        assertFalse(com.example.mvvm_note.domain.AvisSeance.terreMaintenue(1, 4.9));
    }

    @Test
    public void T12_eau_maintenue_a_10_degres_pile() {
        assertTrue(com.example.mvvm_note.domain.AvisSeance.eauMaintenue(1, 10.0));
    }

    @Test
    public void T12_eau_annulee_a_9_9_degres() {
        assertFalse(com.example.mvvm_note.domain.AvisSeance.eauMaintenue(1, 9.9));
    }

    // ---------- Autres niveaux d'air ----------

    @Test
    public void air_mauvais_annule_meme_par_beau_temps() {
        assertFalse(com.example.mvvm_note.domain.AvisSeance.terreMaintenue(4, 25));
        assertFalse(com.example.mvvm_note.domain.AvisSeance.eauMaintenue(5, 25));
    }
}