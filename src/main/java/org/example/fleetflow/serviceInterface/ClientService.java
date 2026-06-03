package org.example.fleetflow.serviceInterface;

import org.example.fleetflow.dto.ClientRequestDTO;
import org.example.fleetflow.dto.ClientResponseDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ClientService {
    ClientResponseDTO ajouterClient(ClientRequestDTO clientDTO);
    List<ClientResponseDTO> listerClients();
    ClientResponseDTO getClient(long id);
    void supprimerClient(long id);
    ClientResponseDTO editClient(long id, ClientRequestDTO client);
    Boolean mailExists(String email);

    Page<ClientResponseDTO> listerClientsPaginer(int page , int size);
    Page<ClientResponseDTO> listerClientsPaginerTrierParChoix(String sortfield,String sortDirection,int page , int size);
}
