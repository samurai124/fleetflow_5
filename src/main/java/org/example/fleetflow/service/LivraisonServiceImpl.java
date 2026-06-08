package org.example.fleetflow.service;

import org.example.fleetflow.dto.LivraisonRequestDTO;
import org.example.fleetflow.dto.LivraisonResponseDTO;
import org.example.fleetflow.Enums.StatutLivraison;
import org.example.fleetflow.Enums.Statutvehicule;
import org.example.fleetflow.mapper.LivraisonMapper;
import org.example.fleetflow.model.Chauffeur;
import org.example.fleetflow.model.Client;
import org.example.fleetflow.model.Livraison;
import org.example.fleetflow.model.Vehicule;
import org.example.fleetflow.repository.ChauffeurRepository;
import org.example.fleetflow.repository.ClientRepository;
import org.example.fleetflow.repository.LivraisonRepository;
import org.example.fleetflow.repository.VehiculeRepository;
import org.example.fleetflow.serviceInterface.LivraisonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class LivraisonServiceImpl implements LivraisonService {

    @Autowired
    LivraisonMapper livraisonMapper;

    @Autowired
    LivraisonRepository livraisonRepository;

    @Autowired
    ClientRepository clientRepository;

    @Autowired
    ChauffeurRepository chauffeurRepository;

    @Autowired
    VehiculeRepository vehiculeRepository;


    @Override
    public List<LivraisonResponseDTO> getAllLivraison() {
        return livraisonMapper.ToDTOs(livraisonRepository.findAll());
    }


    @Override
    public LivraisonResponseDTO createLivraison(LivraisonRequestDTO livraisonRequestDTO){
        Livraison livraison = livraisonMapper.ToMapping(livraisonRequestDTO);
        Client client = clientRepository.findById(livraisonRequestDTO.getClientId())
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));
        livraison.setClient(client);
        livraison.setStatut(StatutLivraison.ENATTENTE);
        return livraisonMapper.ToDTO(livraisonRepository.save(livraison));
    }


    @Override
    @Transactional
    public LivraisonResponseDTO assignerChauffeurEtVehicule(Long livraisonId , Long chauffeurId , Long vehiculeId){
        Livraison livraison = livraisonRepository.findById(livraisonId)
                .orElseThrow(()-> new RuntimeException("Livraison non trouvé"));
        Chauffeur chauffeur = chauffeurRepository.findById(chauffeurId)
                .orElseThrow(() -> new RuntimeException("Chauffeur non trouvé "));
        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new RuntimeException("Vehicule non Trouvé"));

        if (!chauffeur.isDisponible()){
            throw new RuntimeException("Chauffeur n'est pas disponible");
        }
        if (vehicule.getStatut() != Statutvehicule.Disponible){
            throw new RuntimeException("Vehicule n'est pas Dispo");
        }

        livraison.setChauffeur(chauffeur);
        livraison.setVehicule(vehicule);
        livraison.setStatut(StatutLivraison.ENCOURS);

        chauffeur.setDisponible(false);
        vehicule.setStatut(Statutvehicule.Enlivraison);

        chauffeurRepository.save(chauffeur);
        vehiculeRepository.save(vehicule);
        return livraisonMapper.ToDTO(livraisonRepository.save(livraison));

    }



    @Override
    public LivraisonResponseDTO modifierStatus(Long id , StatutLivraison nouveauStatut){
        Livraison livraison = livraisonRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Livraison non Trouvé"));
        livraison.setStatut(nouveauStatut);

        if (nouveauStatut == StatutLivraison.LIVREE){
            if (livraison.getChauffeur() != null) {
                livraison.getChauffeur().setDisponible(true);
                chauffeurRepository.save(livraison.getChauffeur());
            }
            if (livraison.getVehicule() != null) {
                livraison.getVehicule().setStatut(Statutvehicule.Disponible);
                vehiculeRepository.save(livraison.getVehicule());
            }
        }
        return livraisonMapper.ToDTO(livraisonRepository.save(livraison));
    }



    @Override
    public List<LivraisonResponseDTO> getLivraisonParStatut(StatutLivraison statutLiv){
        return livraisonMapper.ToDTOs(livraisonRepository.findByStatut(statutLiv));
    }



    @Override
    public List<LivraisonResponseDTO> getLivraisonParClient(Long clientId){
        return livraisonMapper.ToDTOs(livraisonRepository.findByClientId(clientId));
    }



    @Override
    public List<LivraisonResponseDTO> getLivraisonParChauffeur(Long id){
        return livraisonMapper.ToDTOs(livraisonRepository.findByChauffeurId(id));
    }



    @Override
    public List<LivraisonResponseDTO> getLivraisonParDate(LocalDate dateDepart, LocalDate dateFin){
        return livraisonMapper.ToDTOs(livraisonRepository.findLivraisonsEntreDates(dateDepart,dateFin));
    }


    @Override
    public List<LivraisonResponseDTO> getLivraisonParVille(String ville){
        return livraisonMapper.ToDTOs(livraisonRepository.findByVilleDestination(ville));
    }





    @Override
    public Page<LivraisonResponseDTO> listerLivraisonsPaginer(int page, int size){
        Pageable pageable = PageRequest.of(page,size);
        return livraisonRepository.findAll(pageable).map(livraisonMapper::ToDTO);
    }

    @Override
    public Page<LivraisonResponseDTO> listerLivraisonsPaginerTrier(String sortField, String sortDirection,int page,int size){
        Sort sort = null;
        if (sortDirection.equalsIgnoreCase("asc")){
            sort = Sort.by(sortField).ascending();
        }else {
            sort = Sort.by(sortField).descending();
        }
        Pageable pageable = PageRequest.of(page,size,sort);
        return livraisonRepository.findAll(pageable).map(livraisonMapper::ToDTO);
    }

    @Override
    public Page<LivraisonResponseDTO> listerLivraisonsParStatutPaginer(StatutLivraison statutLivraison,int page,int size){
        Pageable pageable = PageRequest.of(page,size);
        return livraisonRepository.findAllByStatut(statutLivraison,pageable).map(livraisonMapper::ToDTO);
    }











}
