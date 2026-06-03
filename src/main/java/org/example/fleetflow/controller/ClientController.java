package org.example.fleetflow.controller;


import jakarta.validation.Valid;
import org.example.fleetflow.dto.ClientRequestDTO;
import org.example.fleetflow.dto.ClientResponseDTO;
import org.example.fleetflow.service.ClientServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/client")
public class ClientController {


    @Autowired
    private ClientServiceImpl clientService;


    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER', 'ROLE_CLIENT')")
    public List<ClientResponseDTO> listerClients()
    {
        return clientService.listerClients();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER', 'ROLE_CLIENT')")
    public ResponseEntity<?> getClient(
            @PathVariable long id
    ){
        ClientResponseDTO client = clientService.getClient(id);

        if (client == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Le client avec l'ID " + id + " n'existe pas");
        }
        return ResponseEntity.ok(client);
    }



    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    public ResponseEntity<ClientResponseDTO> ajouterClient(
            @Valid
            @RequestBody ClientRequestDTO dto
    ) {
        ClientResponseDTO clientResponse = clientService.ajouterClient(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(clientResponse);
    }








    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    public ResponseEntity<ClientResponseDTO> editerClient(
            @Valid
            @RequestBody ClientRequestDTO dto,
            @PathVariable long id
    ) {
        ClientResponseDTO response = clientService.editClient(id, dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @DeleteMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    public ResponseEntity<Void> supprimerClient(
            @RequestParam long id
    ) {
        clientService.supprimerClient(id);
        return ResponseEntity.ok().build();
    }


    @GetMapping("/paginer")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    public Page<ClientResponseDTO> listerClientsPaginer(
            @RequestParam int page,
            @RequestParam int size
    ){
        return clientService.listerClientsPaginer(page,size);
    }


    @GetMapping("/paginer/trier")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    public Page<ClientResponseDTO> listerClientsPaginerTrierParChoix(
            @RequestParam String  sortField,
            @RequestParam String sortDIrection,
            @RequestParam int page,
            @RequestParam int size
    ){
        return clientService.listerClientsPaginerTrierParChoix(sortField,sortDIrection,page,size);
    }


}