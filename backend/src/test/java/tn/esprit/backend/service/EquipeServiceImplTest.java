package tn.esprit.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;
    @Mock
    EntrepriseRepository entrepriseRepository;
    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl equipeService;

    Equipe equipe;

    @BeforeEach
    void setUp() {
        equipe = new Equipe();
        equipe.setId(1L);
        equipe.setNom("Equipe Backend");
        equipe.setSpecialite("Spring Boot");
    }

    @Test
    void addEquipe_enregistreEtRetourneLEquipe() {
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, equipeService.addEquipe(equipe));
        verify(equipeRepository).save(equipe);
    }

    @Test
    void updateEquipe_enregistreLesModifications() {
        equipe.setSpecialite("DevOps");
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertEquals("DevOps", equipeService.updateEquipe(equipe).getSpecialite());
    }

    @Test
    void deleteEquipe_appelleLeRepository() {
        equipeService.deleteEquipe(1L);

        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeById_retourneLEquipeOuNull() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());

        assertEquals("Equipe Backend", equipeService.getEquipeById(1L).getNom());
        assertNull(equipeService.getEquipeById(99L));
    }

    @Test
    void getAllEquipes_retourneLaListe() {
        when(equipeRepository.findAll()).thenReturn(List.of(equipe));

        assertEquals(1, equipeService.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntreprise_filtreParEntreprise() {
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(equipe));

        List<Equipe> resultat = equipeService.getEquipesByEntreprise(5L);

        assertEquals(1, resultat.size());
        verify(equipeRepository).findByEntrepriseId(5L);
    }

    @Test
    void assignEquipeToEntreprise_rattacheLEquipeALEntreprise() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(5L);
        entreprise.setNom("ESPRIT");
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe resultat = equipeService.assignEquipeToEntreprise(1L, 5L);

        assertSame(entreprise, resultat.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjet_ajouteLeProjetALEquipe() {
        Projet projet = new Projet();
        projet.setId(7L);
        projet.setSujet("Plateforme DevOps");
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(7L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe resultat = equipeService.assignEquipeToProjet(1L, 7L);

        assertTrue(resultat.getProjets().contains(projet));
        verify(equipeRepository).save(equipe);
    }
}
