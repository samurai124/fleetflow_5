package org.example.fleetflow.serviceInterface;

import org.example.fleetflow.Enums.StatutLivraison;
import org.example.fleetflow.dto.LivraisonRequestDTO;
import org.example.fleetflow.dto.LivraisonResponseDTO;
import org.springframework.data.domain.Page;

import java.time.LocalDate;
import java.util.List;

public interface LivraisonService {
    List<LivraisonResponseDTO> getAllLivraison();
    LivraisonResponseDTO createLivraison(LivraisonRequestDTO livraisonRequestDTO);
    LivraisonResponseDTO assignerChauffeurEtVehicule(Long livraisonId , Long chauffeurId , Long vehiculeId);
    LivraisonResponseDTO modifierStatus(Long id , StatutLivraison nouveauStatut);
    List<LivraisonResponseDTO> getLivraisonParStatut(StatutLivraison statutLiv);
    List<LivraisonResponseDTO> getLivraisonParClient(Long clientId);
    List<LivraisonResponseDTO> getLivraisonParChauffeur(Long id);
    List<LivraisonResponseDTO> getLivraisonParDate(LocalDate dateDepart, LocalDate dateFin);
    List<LivraisonResponseDTO> getLivraisonParVille(String ville);


    Page<LivraisonResponseDTO> listerLivraisonsPaginer(int page,int size);
    Page<LivraisonResponseDTO> listerLivraisonsPaginerTrier(String sortField, String sortDirection,int page,int size);
    Page<LivraisonResponseDTO> listerLivraisonsParStatutPaginer(StatutLivraison statutLivraison ,int page,int size);

}
