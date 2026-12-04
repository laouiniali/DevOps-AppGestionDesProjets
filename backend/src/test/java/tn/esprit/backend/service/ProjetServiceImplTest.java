package tn.esprit.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl projetService;

    Projet projet;

    @BeforeEach
    void setUp() {
        projet = new Projet();
        projet.setId(1L);
        projet.setSujet("Plateforme DevOps");
    }

    @Test
    void addProjet_enregistreEtRetourneLeProjet() {
        when(projetRepository.save(projet)).thenReturn(projet);

        assertSame(projet, projetService.addProjet(projet));
        verify(projetRepository).save(projet);
    }

    @Test
    void updateProjet_enregistreLesModifications() {
        projet.setSujet("Pipeline CI/CD");
        when(projetRepository.save(projet)).thenReturn(projet);

        assertEquals("Pipeline CI/CD", projetService.updateProjet(projet).getSujet());
    }

    @Test
    void deleteProjet_appelleLeRepository() {
        projetService.deleteProjet(1L);

        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetById_retourneLeProjetQuandIlExiste() {
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));

        assertEquals("Plateforme DevOps", projetService.getProjetById(1L).getSujet());
    }

    @Test
    void getProjetById_retourneNullQuandIlNExistePas() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetService.getProjetById(99L));
    }

    @Test
    void getAllProjets_retourneLaListe() {
        when(projetRepository.findAll()).thenReturn(List.of(projet));

        assertEquals(1, projetService.getAllProjets().size());
    }
}
