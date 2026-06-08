package org.example.fleetflow.controller;


import jakarta.validation.Valid;
import org.example.fleetflow.dto.ChauffeurRequestDTO;
import org.example.fleetflow.dto.ChauffeurResponseDTO;
import org.example.fleetflow.service.ChauffeurServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chauffeur")
public class ChauffeurController {

    @Autowired
    ChauffeurServiceImpl chauffeurService;

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER', 'ROLE_CHAUFFEUR')")
    public List<ChauffeurResponseDTO> listerChauffeur(){
        return chauffeurService.listerChauffeur();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER', 'ROLE_CHAUFFEUR')")
    public ResponseEntity<ChauffeurResponseDTO> consulterChauffeur(@PathVariable long id) {
        ChauffeurResponseDTO chauffeur = chauffeurService.getChauffeur(id);
        if (chauffeur == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(chauffeur);
    }

    @GetMapping("/disponible")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    public List<ChauffeurResponseDTO> chauffeursDisponible(){
        return chauffeurService.listeChauffeurDisponible();
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    public ResponseEntity<ChauffeurResponseDTO> ajouterChauffeur(
            @Valid
            @RequestBody ChauffeurRequestDTO chauffeurRequestDTO
            ){
        ChauffeurResponseDTO chauffeurResponseDTO = chauffeurService.ajouterChauffeur(chauffeurRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(chauffeurResponseDTO);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    public ResponseEntity<ChauffeurResponseDTO> editerChauffeur(
            @PathVariable long id ,
            @Valid
            @RequestBody ChauffeurRequestDTO chauffeurRequestDTO
    ){
        return ResponseEntity.ok(chauffeurService.editerChauffeur(id, chauffeurRequestDTO));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    public ResponseEntity<Void> supprimerChauffeur(
            @PathVariable long id
    ){
        chauffeurService.supprimerChauffeur(id);
        return ResponseEntity.ok().build();
    }


    @GetMapping("/liste/paginer")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    public Page<ChauffeurResponseDTO> listerPaginer(
            @RequestParam int page,
            @RequestParam int size
    ){
        return chauffeurService.listeChaffeurPaginer(page,size);
    }

    @GetMapping("/liste/paginer/trier")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    public Page<ChauffeurResponseDTO> listerPaginerTrier(
            @RequestParam String sortField,
            @RequestParam String sortDirection,
            @RequestParam int page,
            @RequestParam int size
    ){
        return chauffeurService.listeChauffeurTrierParChoix(sortField,sortDirection,page,size);
    }

    @GetMapping("/liste/paginer/disponible")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    public Page<ChauffeurResponseDTO> listerCHeffourDispo(
            @RequestParam int page,
            @RequestParam int size
    ){
      return chauffeurService.listeChauffeurDisponible(page, size);
    }

}
