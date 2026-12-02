package tn.esprit.rayendorbez4ssa15.Web.Dto;

import lombok.AllArgsConstructor;
import tn.esprit.rayendorbez4ssa15.Domain.CategorieVehicule;

import java.math.BigDecimal;
@AllArgsConstructor
public class VehiculeResponseDto {
    Long id;
    String immatriculation;
    String marque;
    String modele;
    CategorieVehicule categorie;
    BigDecimal tarifjournalier;
    String nomAgence;
}
