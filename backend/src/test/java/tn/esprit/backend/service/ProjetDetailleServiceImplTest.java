package tn.esprit.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    ProjetDetailleRepository projetDetailleRepository;
    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl projetDetailleService;

    ProjetDetaille detail;

    @BeforeEach
    void setUp() {
        detail = new ProjetDetaille();
        detail.setId(1L);
        detail.setDescription("Mise en place du pipeline");
        detail.setTechnologie("Jenkins");
        detail.setCoutProvisoire(1500.0);
        detail.setDateDebut(LocalDate.of(2026, 12, 1));
    }

    @Test
    void addProjetDetaille_enregistreEtRetourneLeDetail() {
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        assertSame(detail, projetDetailleService.addProjetDetaille(detail));
        verify(projetDetailleRepository).save(detail);
    }

    @Test
    void updateProjetDetaille_enregistreLesModifications() {
        detail.setCoutProvisoire(2000.0);
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        assertEquals(2000.0, projetDetailleService.updateProjetDetaille(detail).getCoutProvisoire());
    }

    @Test
    void deleteProjetDetaille_appelleLeRepository() {
        projetDetailleService.deleteProjetDetaille(1L);

        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetailleById_retourneLeDetailOuNull() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(detail));
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());

        assertEquals("Jenkins", projetDetailleService.getProjetDetailleById(1L).getTechnologie());
        assertNull(projetDetailleService.getProjetDetailleById(99L));
    }

    @Test
    void getAllProjetsDetailles_retourneLaListe() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(detail));

        assertEquals(1, projetDetailleService.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjet_filtreParProjet() {
        when(projetDetailleRepository.findByProjetId(3L)).thenReturn(List.of(detail));

        assertEquals(1, projetDetailleService.getProjetDetaillesByProjet(3L).size());
        verify(projetDetailleRepository).findByProjetId(3L);
    }

    @Test
    void assignProjetDetailleToProjet_rattacheLeDetailAuProjet() {
        Projet projet = new Projet();
        projet.setId(3L);
        projet.setSujet("Plateforme DevOps");
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(detail));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        ProjetDetaille resultat = projetDetailleService.assignProjetDetailleToProjet(1L, 3L);

        assertSame(projet, resultat.getProjet());
        verify(projetDetailleRepository).save(detail);
    }
}
