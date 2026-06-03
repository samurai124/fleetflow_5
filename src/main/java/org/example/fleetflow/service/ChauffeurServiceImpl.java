package org.example.fleetflow.service;


import org.example.fleetflow.dto.ChauffeurRequestDTO;
import org.example.fleetflow.dto.ChauffeurResponseDTO;
import org.example.fleetflow.mapper.ChauffeurMapper;
import org.example.fleetflow.model.Chauffeur;
import org.example.fleetflow.repository.ChauffeurRepository;
import org.example.fleetflow.repository.LivraisonRepository;
import org.example.fleetflow.serviceInterface.ChauffeurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;



@Service
public class ChauffeurServiceImpl implements ChauffeurService {

    @Autowired
    ChauffeurRepository chauffeurRepository;

    @Autowired
    ChauffeurMapper chauffeurMapper;

    @Autowired
    LivraisonRepository livraisonRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    @Transactional
    public ChauffeurResponseDTO ajouterChauffeur(ChauffeurRequestDTO chauffeurDTO){
        Chauffeur chauffeur = chauffeurMapper.toEntity(chauffeurDTO);
        chauffeur.setPassword(passwordEncoder.encode(chauffeurDTO.getPassword()));
        return chauffeurMapper.toDto(chauffeurRepository.save(chauffeur));
    }


    @Override
    public List<ChauffeurResponseDTO> listerChauffeur(){

        return chauffeurRepository.findAll()
                .stream()
                .map(v-> {
                    var dto = chauffeurMapper.toDto(v);
                    dto.setLivraisonsCount(livraisonRepository.countLivraisonsByChauffeurId(v.getId()));
                    return dto;})
                .collect(Collectors.toList());
    }

    @Override
    public ChauffeurResponseDTO getChauffeur(long id){
        return chauffeurMapper.toDto(chauffeurRepository.findById(id).orElse(null));
    }

    @Override
    @Transactional
    public ChauffeurResponseDTO editerChauffeur(long id,ChauffeurRequestDTO chauffeurRequestDTO){
        if (chauffeurRepository.findById(id).orElse(null) != null){
            Chauffeur chauffeur = chauffeurMapper.toEntity(chauffeurRequestDTO);
            chauffeur.setId(id);
            chauffeur.setPassword(passwordEncoder.encode(chauffeurRequestDTO.getPassword()));
            ChauffeurResponseDTO chauffeurResponse = chauffeurMapper.toDto(chauffeurRepository.save(chauffeur));
            return chauffeurResponse;
        }
        return null;
    }


    @Override
    @Transactional
    public void supprimerChauffeur(long id){
        chauffeurRepository.deleteById(id);
    }


    @Override
    public List<ChauffeurResponseDTO> listeChauffeurDisponible(){
        return chauffeurMapper.todtolist(chauffeurRepository.findChauffeurByDisponibleTrue());
    }



    @Override
    public Page<ChauffeurResponseDTO> listeChaffeurPaginer(int page,int size){
        Pageable pageable = PageRequest.of(page,size);
        return chauffeurRepository.findAll(pageable).map(chauffeurMapper::toDto);
    }


    @Override
    public Page<ChauffeurResponseDTO> listeChauffeurTrierParChoix(String sortField,String sortDirection,int page,int size){
        Sort sort = null;
        if (sortDirection.equalsIgnoreCase("asc")){
            sort = Sort.by(sortField).ascending();
        }else {
            sort = Sort.by(sortField).descending();
        }
        Pageable pageable = PageRequest.of(page,size,sort);
        return chauffeurRepository.findAll(pageable).map(chauffeurMapper::toDto);

    }

    @Override
    public Page<ChauffeurResponseDTO> listeChauffeurDisponible(int page,int size){
        Pageable pageable = PageRequest.of(page,size);
        return chauffeurRepository.findChauffeurByDisponibleTrue(pageable).map(chauffeurMapper::toDto);
    }


}
