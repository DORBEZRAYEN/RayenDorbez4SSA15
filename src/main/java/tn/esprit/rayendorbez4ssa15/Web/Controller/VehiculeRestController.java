package tn.esprit.rayendorbez4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.rayendorbez4ssa15.Domain.Vehicule;
import tn.esprit.rayendorbez4ssa15.Services.IVehiculeService;

import java.util.List;

@Tag(name = "gestionvehicule")
@RestController
@RequiredArgsConstructor
@RequestMapping("vehicule")
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Récupérer la liste complète des véhicules")
    @GetMapping
    public List<Vehicule> findAll() {
        return vehiculeService.getAllVehicules();
    }

    @Operation(summary = "Récupérer un véhicule par identifiant")
    @GetMapping("/{id}")
    public Vehicule findById(@PathVariable Long id) {
        return vehiculeService.getVehiculeById(id);
    }

    @Operation(summary = "Ajouter un véhicule")
    @PostMapping
    public Vehicule create(@RequestBody Vehicule vehicule) {
        return vehiculeService.createVehicule(vehicule);
    }

    @Operation(summary = "Modifier un véhicule")
    @PutMapping
    public Vehicule update(@RequestBody Vehicule vehicule) {
        return vehiculeService.updateVehicule(vehicule);
    }

    @Operation(summary = "Supprimer un véhicule par identifiant")
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @Operation(summary = "Ajouter un véhicule et l'affecter à une agence")
    @PostMapping("/{idagence}")
    public Vehicule assignedVehicule(@RequestBody Vehicule vehicule, @PathVariable Long idagence) {
        return vehiculeService.assignedVehicule(vehicule, idagence);
    }

    @Operation(summary = "Affecter un équipement à un véhicule")
    @PutMapping("/{idequipement}/{idvehicule}")
    public Vehicule assignedVehiculeToEquipement(@PathVariable Long idequipement, @PathVariable Long idvehicule) {
        return vehiculeService.assignedVehiculeToEquipement(idequipement, idvehicule);
    }

    @Operation(summary = "Ajouter un véhicule avec ses équipements et l'affecter à une agence")
    @PostMapping("/addVehiculewithequipementassignedtoagence/{idagence}")
    public Vehicule addvehiculewithequipementassignedtoagence(@RequestBody Vehicule vehicule, @PathVariable Long idagence) {
        return vehiculeService.addvehiculewithequipementassignedtoagence(vehicule, idagence);
    }

    @Operation(summary = "Désaffecter un véhicule de son agence")
    @PutMapping("/unassign/{idvehicule}")
    public Vehicule unassignVehicule(@PathVariable Long idvehicule) {
        return vehiculeService.unassignVehicule(idvehicule);
    }

    @Operation(summary = "Désaffecter un équipement d'un véhicule")
    @PutMapping("/unassign/{idequipement}/{idvehicule}")
    public Vehicule unassignVehiculeFromEquipement(@PathVariable Long idequipement, @PathVariable Long idvehicule) {
        return vehiculeService.unassignVehiculeFromEquipement(idequipement, idvehicule);
    }
}