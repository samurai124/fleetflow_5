package org.example.fleetflow.service;

import org.example.fleetflow.dto.VehiculeRequestDTO;
import org.example.fleetflow.Enums.Statutvehicule;
import org.example.fleetflow.dto.VehiculeResponseDTO;
import org.example.fleetflow.mapper.VehiculeMapper;
import org.example.fleetflow.model.Vehicule;
import org.example.fleetflow.repository.VehiculeRepository;
import org.example.fleetflow.serviceInterface.VehiculeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehiculeServiceImpl implements VehiculeService {

    @Autowired
    VehiculeRepository vehiculeRepository;

    @Autowired
    VehiculeMapper vehiculeMapper;


    @Override
    public List<VehiculeResponseDTO> getAllVehicules() {
        return vehiculeMapper.toDTOs(vehiculeRepository.findAll());
    }


    @Override
    public VehiculeResponseDTO getVehiculeById(Long id) {
        Vehicule vehicule = vehiculeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Véhicule non trouvé avec id : " + id));
        return vehiculeMapper.toDTO(vehicule);
    }


    @Override
    public VehiculeResponseDTO createVehicule(VehiculeRequestDTO vehiculeRequestDTO) {
        Vehicule vehicule = vehiculeMapper.toEntity(vehiculeRequestDTO);
        return vehiculeMapper.toDTO(vehiculeRepository.save(vehicule));
    }


    @Override
    public VehiculeResponseDTO updateVehicule(Long id, VehiculeRequestDTO vehiculeRequestDTO) {
        Vehicule existing = vehiculeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Véhicule non trouvé avec id : " + id));
        existing.setMatricule(vehiculeRequestDTO.getMatricule());
        existing.setType(vehiculeRequestDTO.getType());
        existing.setCapacite(vehiculeRequestDTO.getCapacite());
        existing.setStatut(vehiculeRequestDTO.getStatut());
        return vehiculeMapper.toDTO(vehiculeRepository.save(existing));
    }


    @Override
    public void deleteVehicule(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new RuntimeException("Véhicule non trouvé avec id : " + id);
        }
        vehiculeRepository.deleteById(id);
    }



    @Override
    public List<VehiculeResponseDTO> getVehiculesDisponibles() {
        return vehiculeMapper.toDTOs(vehiculeRepository.findByStatut(Statutvehicule.Disponible));
    }


    @Override
    public List<VehiculeResponseDTO> getVehiculesParCapacite(Double capacite) {
        return vehiculeMapper.toDTOs(vehiculeRepository.findByCapaciteGreaterThan(capacite));
    }






    @Override
    public Page<VehiculeResponseDTO> listerVehiculesPaginer(int page, int size){
        return vehiculeRepository.findAll(PageRequest.of(page,size)).map(vehiculeMapper::toDTO);
    }

    @Override
    public Page<VehiculeResponseDTO> listerVehiculesDisponibilPaginer(int page, int size){
        return vehiculeRepository.findAllByStatut(Statutvehicule.Disponible, PageRequest.of(page,size)).map(vehiculeMapper::toDTO);
    }

    @Override
    public Page<VehiculeResponseDTO> listerVehiculesPaginerTrier(String sortField,String sortDirection,int page,int size){
        Sort sort = null;
        if (sortDirection.equalsIgnoreCase("asc")){
            sort = Sort.by(sortField).ascending();
        }else {
            sort = Sort.by(sortField).descending();
        }
        Pageable pageable = PageRequest.of(page,size,sort);
        return vehiculeRepository.findAll(pageable).map(vehiculeMapper::toDTO);
    }





}
