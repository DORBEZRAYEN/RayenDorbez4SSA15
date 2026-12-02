package tn.esprit.rayendorbez4ssa15.Services.Impls;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.rayendorbez4ssa15.Domain.Agence;
import tn.esprit.rayendorbez4ssa15.Domain.Equipement;
import tn.esprit.rayendorbez4ssa15.Domain.Vehicule;
import tn.esprit.rayendorbez4ssa15.Repositories.IAgenceRepository;
import tn.esprit.rayendorbez4ssa15.Repositories.IEquipementRepository;
import tn.esprit.rayendorbez4ssa15.Repositories.IVehiculeRepository;
import tn.esprit.rayendorbez4ssa15.Services.IVehiculeService;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;

    @Override
    public Vehicule createVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehiculeById(Long id) {
        return vehiculeRepository.findById(id).orElse(null);
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getAllVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule assignedVehicule(Vehicule vehicule, Long idagence) {
        Agence agence = agenceRepository.findById(idagence)
                .orElse(null);
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule assignedVehiculeToEquipement(Long idequipement, Long idvehicule) {
        Vehicule vehicule = getVehiculeById(idvehicule);
        Equipement equipement = equipementRepository.findById(idequipement).orElse(
                null);
        if(vehicule != null && equipement != null) {
            if(vehicule.getEquipements() == null) {
                vehicule.setEquipements(new ArrayList<>());
            }
            vehicule.getEquipements().add(equipement);
            return vehiculeRepository.save(vehicule);
        }
        return null;
    }

    @Override
    public Vehicule addvehiculewithequipementassignedtoagence(Vehicule vehicule, Long idagence) {
        Agence agence = agenceRepository.findById(idagence)
                .orElse(null);
        if(agence != null) {
            vehicule.setAgence(agence);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignVehicule(Long idVehicule) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElse(null);
        if (vehicule == null) {
            return null;
        }
        vehicule.setAgence(null);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignVehiculeFromEquipement(Long idequipement, Long idvehicule) {
        Vehicule vehicule = vehiculeRepository.findById(idvehicule).orElse(null);
        if (vehicule == null) {
            return null;
        }
        vehicule.getEquipements().removeIf(e -> e.getIdEquipement().equals(idequipement));
        return vehiculeRepository.save(vehicule);
    }
}