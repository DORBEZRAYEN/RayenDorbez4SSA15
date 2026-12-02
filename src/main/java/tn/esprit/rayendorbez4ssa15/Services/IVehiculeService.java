package tn.esprit.rayendorbez4ssa15.Services;

import tn.esprit.rayendorbez4ssa15.Domain.Vehicule;

import java.util.List;

public interface IVehiculeService {
    Vehicule createVehicule(Vehicule vehicule);

    Vehicule getVehiculeById(Long id);

    Vehicule updateVehicule(Vehicule vehicule);

    void deleteVehicule(Long id);

    List<Vehicule> getAllVehicules();

    Vehicule assignedVehicule(Vehicule vehicule, Long idagence);

    Vehicule assignedVehiculeToEquipement(Long idequipement, Long idvehicule);

    Vehicule addvehiculewithequipementassignedtoagence(Vehicule vehicule, Long idagence);

    Vehicule unassignVehicule(Long idVehicule);

    Vehicule unassignVehiculeFromEquipement(Long idequipement, Long idvehicule);
}