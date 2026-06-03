package org.example.fleetflow.service;


import org.example.fleetflow.dto.ClientRequestDTO;
import org.example.fleetflow.dto.ClientResponseDTO;
import org.example.fleetflow.mapper.ClientMapper;
import org.example.fleetflow.model.Client;
import org.example.fleetflow.repository.ClientRepository;
import org.example.fleetflow.serviceInterface.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.parameters.P;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ClientServiceImpl implements ClientService {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private ClientMapper clientMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    @Transactional
    public ClientResponseDTO ajouterClient(ClientRequestDTO clientDTO) {
        if (clientRepository.existsClientByEmail(clientDTO.getEmail())) {
            throw new RuntimeException("Un client avec cet email existe déjà");
        }
        Client client = clientMapper.toEntity(clientDTO);
        client.setPassword(passwordEncoder.encode(clientDTO.getPassword()));
        ClientResponseDTO clientSaved = clientMapper.toDto(clientRepository.save(client));
        return clientSaved;
    }
    @Override
    public List<ClientResponseDTO> listerClients() {
        return clientMapper.toDtoList(clientRepository.findAll());
    }
    @Override
    public ClientResponseDTO getClient(long id) {
        return clientMapper.toDto(clientRepository.findById(id).orElse(null));
    }

    @Override
    @Transactional
    public void supprimerClient(long id) {
        clientRepository.deleteById(id);
    }
    @Override
    @Transactional
    public ClientResponseDTO editClient(long id, ClientRequestDTO client) {
        if (clientRepository.findById(id).orElse(null) != null) {
            Client client1 = clientMapper.toEntity(client);
            client1.setId(id);
            client1.setPassword(passwordEncoder.encode(client.getPassword()));
            return clientMapper.toDto(clientRepository.save(client1));
        } else {
            return null;
        }
    }

    @Override
    public Boolean mailExists(String email) {
        return clientRepository.existsByEmail(email);
    }



    @Override
    public Page<ClientResponseDTO> listerClientsPaginer(int page,int size){
        Pageable pageable = PageRequest.of(page,size);
        return clientRepository.findAll(pageable).map(clientMapper::toDto);
    }

    @Override
    public Page<ClientResponseDTO> listerClientsPaginerTrierParChoix(String sortField,String sortDirection,int page,int size){
        Sort sort = null;
        if (sortDirection.equalsIgnoreCase("asc")){
            sort = Sort.by(sortField).ascending();
        }else {
            sort = Sort.by(sortField).descending();
        }
        Pageable pageable = PageRequest.of(page,size,sort);
        return clientRepository.findAll(pageable).map(clientMapper::toDto);
    }
}