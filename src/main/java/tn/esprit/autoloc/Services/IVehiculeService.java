package tn.esprit.autoloc.Services;

import jakarta.validation.Valid;
import tn.esprit.autoloc.domain.Vehicule;

import java.util.List;
import java.util.Optional;

public interface IVehiculeService {

    Vehicule addVehicule(Vehicule vehicule);

    List<Vehicule> getAllVehicules();

    Optional<Vehicule> getVehiculeById(Long id);

    Vehicule modifierVehicule(Vehicule vehicule, Long id);

    void supprimerVehicule(Long id);

    Vehicule assignToAgence(Long vehiculeId, Long agenceId);
    Vehicule assignToEquipement(Long vehiculeId, Long equipementId);
    Vehicule removeFromAgence(Long vehiculeId);

    Vehicule changeAgence(Long vehiculeId, Long newAgenceId);

    Vehicule addVehiculeWithEquipement(tn.esprit.autoloc.web.dto.@Valid VehiculeEquipementCreationRequest request);

    List<tn.esprit.autoloc.web.dto.VehiculeDto> getAllVehiculesDto();

    Optional<Object> getVehiculeDtoById(Long id);
}
