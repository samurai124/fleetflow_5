package org.example.fleetflow.serviceInterface;

import org.example.fleetflow.dto.ChauffeurRequestDTO;
import org.example.fleetflow.dto.ChauffeurResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ChauffeurService {
    ChauffeurResponseDTO ajouterChauffeur(ChauffeurRequestDTO chauffeurDTO);
    List<ChauffeurResponseDTO> listerChauffeur();
    ChauffeurResponseDTO getChauffeur(long id);
    ChauffeurResponseDTO editerChauffeur(long id,ChauffeurRequestDTO chauffeurRequestDTO);
    void supprimerChauffeur(long id);
    List<ChauffeurResponseDTO> listeChauffeurDisponible();


    Page<ChauffeurResponseDTO> listeChaffeurPaginer(int page,int size);
    Page<ChauffeurResponseDTO> listeChauffeurTrierParChoix(String sortField,String sortDirection,int page,int size);
    Page<ChauffeurResponseDTO> listeChauffeurDisponible(int page,int size);

}
