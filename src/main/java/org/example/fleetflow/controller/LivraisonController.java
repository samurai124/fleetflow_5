package org.example.fleetflow.controller;

import org.example.fleetflow.dto.LivraisonRequestDTO;
import org.example.fleetflow.dto.LivraisonResponseDTO;
import org.example.fleetflow.Enums.StatutLivraison;
import org.example.fleetflow.service.LivraisonServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;


@RestController
@RequestMapping("/livraison")
public class LivraisonController {


    @Autowired
    private LivraisonServiceImpl livraisonService;

    @GetMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    @Operation( summary = "Lister tous les Livraisons")
    public ResponseEntity<List<LivraisonResponseDTO>> getAllLivraisons(){
        return ResponseEntity.ok(livraisonService.getAllLivraison());
    }

    @PostMapping
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    @Operation(summary = "Creer une Livraison")
    public ResponseEntity<LivraisonResponseDTO> createLivraison(@RequestBody LivraisonRequestDTO livraisonRequestDTO){
          return ResponseEntity.status(HttpStatus.CREATED).body(livraisonService.createLivraison(livraisonRequestDTO));
    }

    @PutMapping("/{id}/assigner")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    @Operation(summary = "Assigner Chauffeur et Vehicule")
    public ResponseEntity<LivraisonResponseDTO> assignerChauffeurEtVehicule(@PathVariable Long id ,
                                                                            @RequestParam Long chauffeurId,
                                                                            @RequestParam Long vehiculeId){
        return ResponseEntity.ok(livraisonService.assignerChauffeurEtVehicule(id,chauffeurId,vehiculeId));
    }

    @PutMapping("/{id}/statut")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    @Operation(summary = "Modifier Statut du Livraison")
    public ResponseEntity<LivraisonResponseDTO> modifierStatut(@PathVariable Long id,
                                                               @RequestParam StatutLivraison statutLiv){
        return ResponseEntity.ok(livraisonService.modifierStatus(id,statutLiv));
    }


    @GetMapping("/statut")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    @Operation(summary = "Livraisons par statut")
    public ResponseEntity<List<LivraisonResponseDTO>> getByStatut(@RequestParam StatutLivraison statut) {
        return ResponseEntity.ok(livraisonService.getLivraisonParStatut(statut));
    }

    @GetMapping("/client/{clientId}")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER', 'ROLE_CLIENT')")
    @Operation(summary = "Livraisons d'un client")
    public ResponseEntity<List<LivraisonResponseDTO>> getByClient(@PathVariable Long clientId) {
        return ResponseEntity.ok(livraisonService.getLivraisonParClient(clientId));
    }

    @GetMapping("/dates")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    @Operation(summary = "Livraisons entre deux dates")
    public ResponseEntity<List<LivraisonResponseDTO>> getEntreDates(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return ResponseEntity.ok(livraisonService.getLivraisonParDate(debut, fin));
    }

    @GetMapping("/ville")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    @Operation(summary = "Livraisons par ville destination")
    public ResponseEntity<List<LivraisonResponseDTO>> getByVille(@RequestParam String ville) {
        return ResponseEntity.ok(livraisonService.getLivraisonParVille(ville));
    }


    @GetMapping("/lister/paginer")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    public Page<LivraisonResponseDTO> listerLivraisonsPaginer(
            @RequestParam int page,
            @RequestParam int size
    ){
        return livraisonService.listerLivraisonsPaginer(page,size);
    }


    @GetMapping("/lister/paginer/trier")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    public Page<LivraisonResponseDTO> listerLivraisonsPaginerTrier(
            @RequestParam String sortField,
            @RequestParam String sortDirection,
            @RequestParam int page,
            @RequestParam int size
    ){
        return livraisonService.listerLivraisonsPaginerTrier(sortField,sortDirection,page,size);
    }



    @GetMapping("/lister/statut/paginer")
    @PreAuthorize("hasAnyAuthority('ROLE_ADMIN', 'ROLE_MANAGER')")
    public Page<LivraisonResponseDTO> listerLivraisonsParStatutPaginer(
            @RequestParam StatutLivraison statut,
            @RequestParam int page,
            @RequestParam int size
    ){
        return livraisonService.listerLivraisonsParStatutPaginer(statut,page,size);
    }












}
