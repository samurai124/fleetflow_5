package org.example.fleetflow.serviceInterface;

import org.example.fleetflow.dto.VehiculeRequestDTO;
import org.example.fleetflow.dto.VehiculeResponseDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface VehiculeService {
    List<VehiculeResponseDTO> getAllVehicules();
    VehiculeResponseDTO getVehiculeById(Long id);
    VehiculeResponseDTO createVehicule(VehiculeRequestDTO vehiculeRequestDTO);
    VehiculeResponseDTO updateVehicule(Long id, VehiculeRequestDTO vehiculeRequestDTO);
    void deleteVehicule(Long id);
    List<VehiculeResponseDTO> getVehiculesDisponibles();
    List<VehiculeResponseDTO> getVehiculesParCapacite(Double capacite);

    Page<VehiculeResponseDTO> listerVehiculesPaginer(int page,int size);
    Page<VehiculeResponseDTO> listerVehiculesDisponibilPaginer(int page,int size);
    Page<VehiculeResponseDTO> listerVehiculesPaginerTrier(String sortField,String sortDirection,int page,int size);

}
