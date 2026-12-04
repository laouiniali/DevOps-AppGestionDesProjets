package tn.esprit.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl entrepriseService;

    Entreprise entreprise;

    @BeforeEach
    void setUp() {
        entreprise = new Entreprise();
        entreprise.setId(1L);
        entreprise.setNom("ESPRIT");
        entreprise.setAdresse("Ariana, Tunisie");
    }

    @Test
    void addEntreprise_enregistreEtRetourneLEntreprise() {
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        Entreprise resultat = entrepriseService.addEntreprise(entreprise);

        assertSame(entreprise, resultat);
        verify(entrepriseRepository, times(1)).save(entreprise);
    }

    @Test
    void updateEntreprise_enregistreLesModifications() {
        entreprise.setAdresse("Tunis");
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        Entreprise resultat = entrepriseService.updateEntreprise(entreprise);

        assertEquals("Tunis", resultat.getAdresse());
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void deleteEntreprise_appelleLeRepository() {
        entrepriseService.deleteEntreprise(1L);

        verify(entrepriseRepository, times(1)).deleteById(1L);
    }

    @Test
    void getEntrepriseById_retourneLEntrepriseQuandElleExiste() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));

        Entreprise resultat = entrepriseService.getEntrepriseById(1L);

        assertEquals("ESPRIT", resultat.getNom());
    }

    @Test
    void getEntrepriseById_retourneNullQuandElleNExistePas() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(entrepriseService.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprises_retourneLaListe() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(entreprise, new Entreprise()));

        List<Entreprise> resultat = entrepriseService.getAllEntreprises();

        assertEquals(2, resultat.size());
        verify(entrepriseRepository).findAll();
    }
}
